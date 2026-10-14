package com.acme.finance.regreport.submission.exception;

import java.util.List;

/** A rule a regional submission threshold must pass. Check returns its problems, or none. */
public interface RegionalSubmissionThresholdRule {
    List<String> check(RegionalSubmissionThreshold item);
}
