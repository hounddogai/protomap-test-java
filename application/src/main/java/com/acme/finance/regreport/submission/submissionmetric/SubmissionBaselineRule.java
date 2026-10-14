package com.acme.finance.regreport.submission.submissionmetric;

import java.util.List;

/** A rule a submission baseline must pass. Check returns its problems, or none. */
public interface SubmissionBaselineRule {
    List<String> check(SubmissionBaseline item);
}
