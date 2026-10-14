package com.acme.finance.regreport.submission.budget;

/** One step of the submission slot calculation. */
public interface SubmissionSlotStep {
    String describe();

    double adjust(SubmissionSlot item, double value);
}
