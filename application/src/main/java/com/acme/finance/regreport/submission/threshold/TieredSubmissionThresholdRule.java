package com.acme.finance.regreport.submission.threshold;

import java.util.List;

/** A rule a tiered submission threshold must pass. Check returns its problems, or none. */
public interface TieredSubmissionThresholdRule {
    List<String> check(TieredSubmissionThreshold item);
}
