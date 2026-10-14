package com.acme.finance.regreport.submission.draft;

import java.util.List;

/** A rule a weighted submission cycle must pass. Check returns its problems, or none. */
public interface WeightedSubmissionCycleRule {
    List<String> check(WeightedSubmissionCycle item);
}
