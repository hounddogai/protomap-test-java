package com.acme.finance.regreport.submission.draft;

/** One step of the submission audit calculation. */
public interface SubmissionAuditFactor {
    String describe();

    double adjust(SubmissionAudit item, double value);
}
