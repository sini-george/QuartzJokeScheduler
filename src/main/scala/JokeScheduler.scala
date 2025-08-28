import org.quartz.impl.StdSchedulerFactory
import org.quartz.{CronScheduleBuilder, JobBuilder, SimpleScheduleBuilder, TriggerBuilder}
import schedulers.JokeJob

object JokeScheduler extends App {
  val scheduler = StdSchedulerFactory.getDefaultScheduler
  scheduler.start()

  // Define the job
  val job = JobBuilder.newJob(classOf[JokeJob])
    .withIdentity("jokeJob", "funGroup")
    .build()

  val cronSchedule = CronScheduleBuilder.cronSchedule("0/10 * * * * ?")

  // Define a trigger: every 20 seconds
  val trigger = TriggerBuilder.newTrigger()
    .withIdentity("jokeTrigger", "funGroup")
    .withSchedule(cronSchedule)
    .build()

  // Schedule it
  scheduler.scheduleJob(job, trigger)

  sys.addShutdownHook{
    println("Shutting down scheduler...")
    scheduler.shutdown(true)
    println("Scheduler stopped")
  }

  println("Press Ctrl+C to exit")
  Thread.currentThread().join()
}