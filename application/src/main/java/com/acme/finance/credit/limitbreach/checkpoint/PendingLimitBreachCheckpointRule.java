package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;

/** A rule a pending limit breach checkpoint must pass. Check returns its problems, or none. */
public interface PendingLimitBreachCheckpointRule {
    List<String> check(PendingLimitBreachCheckpoint item);
}
