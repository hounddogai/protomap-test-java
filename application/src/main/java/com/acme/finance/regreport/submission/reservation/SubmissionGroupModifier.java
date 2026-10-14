package com.acme.finance.regreport.submission.reservation;

/** One step of the submission group calculation. */
public interface SubmissionGroupModifier {
    String describe();

    double adjust(SubmissionGroup item, double value);
}
