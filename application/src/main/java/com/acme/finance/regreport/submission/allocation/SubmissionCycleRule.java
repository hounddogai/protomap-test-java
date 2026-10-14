package com.acme.finance.regreport.submission.allocation;

import java.util.List;

/** A rule a submission cycle must pass. Check returns its problems, or none. */
public interface SubmissionCycleRule {
    List<String> check(SubmissionCycle item);
}
