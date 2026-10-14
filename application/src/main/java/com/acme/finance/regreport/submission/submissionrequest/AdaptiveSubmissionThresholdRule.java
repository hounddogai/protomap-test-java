package com.acme.finance.regreport.submission.submissionrequest;

import java.util.List;

/** A rule a adaptive submission threshold must pass. Check returns its problems, or none. */
public interface AdaptiveSubmissionThresholdRule {
    List<String> check(AdaptiveSubmissionThreshold item);
}
