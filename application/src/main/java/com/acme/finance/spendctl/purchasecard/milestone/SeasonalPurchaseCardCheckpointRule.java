package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.List;

/** A rule a seasonal purchase card checkpoint must pass. Check returns its problems, or none. */
public interface SeasonalPurchaseCardCheckpointRule {
    List<String> check(SeasonalPurchaseCardCheckpoint item);
}
