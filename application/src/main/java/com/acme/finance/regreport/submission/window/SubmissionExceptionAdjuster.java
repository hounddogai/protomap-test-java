package com.acme.finance.regreport.submission.window;

/** One step of the submission exception calculation. */
public interface SubmissionExceptionAdjuster {
    String describe();

    double adjust(SubmissionException item, double value);
}
