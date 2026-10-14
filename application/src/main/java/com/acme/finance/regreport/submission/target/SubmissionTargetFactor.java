package com.acme.finance.regreport.submission.target;

/** One step of the submission target calculation. */
public interface SubmissionTargetFactor {
    String describe();

    double adjust(SubmissionTarget item, double value);
}
