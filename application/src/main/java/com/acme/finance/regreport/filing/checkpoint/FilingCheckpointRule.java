package com.acme.finance.regreport.filing.checkpoint;

import java.util.List;

/** A rule a filing checkpoint must pass. Check returns its problems, or none. */
public interface FilingCheckpointRule {
    List<String> check(FilingCheckpoint item);
}
