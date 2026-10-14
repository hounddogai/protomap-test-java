package com.acme.finance.regreport.submission.reservation;

/** One step of the submission schedule calculation. */
public interface SubmissionScheduleFactor {
    String describe();

    double adjust(SubmissionSchedule item, double value);
}
