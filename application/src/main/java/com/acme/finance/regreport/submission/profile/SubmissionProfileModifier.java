package com.acme.finance.regreport.submission.profile;

/** One step of the submission profile calculation. */
public interface SubmissionProfileModifier {
    String describe();

    double adjust(SubmissionProfile item, double value);
}
