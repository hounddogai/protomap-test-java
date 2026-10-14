package com.acme.finance.regreport.submission.metric;

import java.util.List;

/** A rule a submission metric must pass. Check returns its problems, or none. */
public interface SubmissionMetricRule {
    List<String> check(SubmissionMetric item);
}
