package com.acme.finance.revrec.billing.snapshot;

import java.util.List;

/** A rule a scheduled billing checkpoint must pass. Check returns its problems, or none. */
public interface ScheduledBillingCheckpointRule {
    List<String> check(ScheduledBillingCheckpoint item);
}
