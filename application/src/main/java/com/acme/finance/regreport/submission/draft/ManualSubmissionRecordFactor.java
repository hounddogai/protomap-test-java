package com.acme.finance.regreport.submission.draft;

/** One step of the manual submission record calculation. */
public interface ManualSubmissionRecordFactor {
    String describe();

    double adjust(ManualSubmissionRecord item, double value);
}
