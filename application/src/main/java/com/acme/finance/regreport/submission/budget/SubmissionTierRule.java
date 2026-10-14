package com.acme.finance.regreport.submission.budget;

import java.util.List;

/** A rule a submission tier must pass. Check returns its problems, or none. */
public interface SubmissionTierRule {
    List<String> check(SubmissionTier item);
}
