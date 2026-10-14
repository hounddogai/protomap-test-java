package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.List;

/** A rule a scheduled cash position checkpoint must pass. Check returns its problems, or none. */
public interface ScheduledCashPositionCheckpointRule {
    List<String> check(ScheduledCashPositionCheckpoint item);
}
