package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.List;

/** A rule a strict filing checkpoint must pass. Check returns its problems, or none. */
public interface StrictFilingCheckpointRule {
    List<String> check(StrictFilingCheckpoint item);
}
