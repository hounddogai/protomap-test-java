package com.acme.finance.revrec.billing.checkpoint;

import java.util.List;

/** A rule a billing checkpoint must pass. Check returns its problems, or none. */
public interface BillingCheckpointRule {
    List<String> check(BillingCheckpoint item);
}
