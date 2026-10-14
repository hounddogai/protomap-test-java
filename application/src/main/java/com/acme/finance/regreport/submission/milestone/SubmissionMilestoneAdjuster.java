package com.acme.finance.regreport.submission.milestone;

/** One step of the submission milestone calculation. */
public interface SubmissionMilestoneAdjuster {
    String describe();

    double adjust(SubmissionMilestone item, double value);
}
