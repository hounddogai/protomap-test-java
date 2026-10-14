package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.List;

/** A rule a sweep checkpoint must pass. Check returns its problems, or none. */
public interface SweepCheckpointRule {
    List<String> check(SweepCheckpoint item);
}
