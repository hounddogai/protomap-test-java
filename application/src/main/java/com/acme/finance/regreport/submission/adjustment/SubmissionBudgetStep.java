package com.acme.finance.regreport.submission.adjustment;

/** One step of the submission budget calculation. */
public interface SubmissionBudgetStep {
    String describe();

    double adjust(SubmissionBudget item, double value);
}
