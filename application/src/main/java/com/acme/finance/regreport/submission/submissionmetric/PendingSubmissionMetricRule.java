package com.acme.finance.regreport.submission.submissionmetric;

import java.util.List;

/** A rule a pending submission metric must pass. Check returns its problems, or none. */
public interface PendingSubmissionMetricRule {
    List<String> check(PendingSubmissionMetric item);
}
