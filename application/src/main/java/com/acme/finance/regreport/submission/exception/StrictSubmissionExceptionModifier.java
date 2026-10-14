package com.acme.finance.regreport.submission.exception;

/** One step of the strict submission exception calculation. */
public interface StrictSubmissionExceptionModifier {
    String describe();

    double adjust(StrictSubmissionException item, double value);
}
