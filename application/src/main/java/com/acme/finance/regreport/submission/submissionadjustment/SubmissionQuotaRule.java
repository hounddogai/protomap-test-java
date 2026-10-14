package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;

/** A rule a submission quota must pass. Check returns its problems, or none. */
public interface SubmissionQuotaRule {
    List<String> check(SubmissionQuota item);
}
