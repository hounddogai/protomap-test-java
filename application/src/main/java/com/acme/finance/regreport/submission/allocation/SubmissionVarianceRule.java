package com.acme.finance.regreport.submission.allocation;

import java.util.List;

/** A rule a submission variance must pass. Check returns its problems, or none. */
public interface SubmissionVarianceRule {
    List<String> check(SubmissionVariance item);
}
