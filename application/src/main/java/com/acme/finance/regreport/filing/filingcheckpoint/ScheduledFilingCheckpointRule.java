package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.List;

/** A rule a scheduled filing checkpoint must pass. Check returns its problems, or none. */
public interface ScheduledFilingCheckpointRule {
    List<String> check(ScheduledFilingCheckpoint item);
}
