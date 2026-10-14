package com.acme.finance.regreport.submission.draft;

import java.util.List;

/** A rule a submission audit must pass. Check returns its problems, or none. */
public interface SubmissionAuditRule {
    List<String> check(SubmissionAudit item);
}
