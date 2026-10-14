package com.acme.finance.regreport.submission.cycle;

import java.util.List;

/** A rule a global submission cycle must pass. Check returns its problems, or none. */
public interface GlobalSubmissionCycleRule {
    List<String> check(GlobalSubmissionCycle item);
}
