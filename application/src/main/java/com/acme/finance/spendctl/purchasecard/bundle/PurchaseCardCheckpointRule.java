package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;

/** A rule a purchase card checkpoint must pass. Check returns its problems, or none. */
public interface PurchaseCardCheckpointRule {
    List<String> check(PurchaseCardCheckpoint item);
}
