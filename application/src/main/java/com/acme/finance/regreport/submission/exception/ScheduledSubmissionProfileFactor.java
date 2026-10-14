package com.acme.finance.regreport.submission.exception;

/** One step of the scheduled submission profile calculation. */
public interface ScheduledSubmissionProfileFactor {
    String describe();

    double adjust(ScheduledSubmissionProfile item, double value);
}
