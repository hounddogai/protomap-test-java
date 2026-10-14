package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;

/** A rule a manual purchase card checkpoint must pass. Check returns its problems, or none. */
public interface ManualPurchaseCardCheckpointRule {
    List<String> check(ManualPurchaseCardCheckpoint item);
}
