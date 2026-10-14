package com.acme.finance.regreport.submission.submissionbudget;

import java.util.List;

/** A rule a submission threshold must pass. Check returns its problems, or none. */
public interface SubmissionThresholdRule {
    List<String> check(SubmissionThreshold item);
}
