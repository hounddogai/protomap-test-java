package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;

/** A rule a scheduled purchase card checkpoint must pass. Check returns its problems, or none. */
public interface ScheduledPurchaseCardCheckpointRule {
    List<String> check(ScheduledPurchaseCardCheckpoint item);
}
