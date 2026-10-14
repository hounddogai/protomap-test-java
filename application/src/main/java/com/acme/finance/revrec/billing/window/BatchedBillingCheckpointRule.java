package com.acme.finance.revrec.billing.window;

import java.util.List;

/** A rule a batched billing checkpoint must pass. Check returns its problems, or none. */
public interface BatchedBillingCheckpointRule {
    List<String> check(BatchedBillingCheckpoint item);
}
