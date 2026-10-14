package com.acme.finance.regreport.submission.metric;

import java.util.List;

/** A rule a submission agreement must pass. Check returns its problems, or none. */
public interface SubmissionAgreementRule {
    List<String> check(SubmissionAgreement item);
}
