package com.acme.finance.regreport.submission.submissionrequest;

/** One step of the submission preference calculation. */
public interface SubmissionPreferenceAdjuster {
    String describe();

    double adjust(SubmissionPreference item, double value);
}
