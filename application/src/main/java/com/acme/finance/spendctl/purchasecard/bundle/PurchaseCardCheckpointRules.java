package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardCheckpointRules {
    private PurchaseCardCheckpointRules() {}

    public static PurchaseCardCheckpointValidator defaultPurchaseCardCheckpointValidator() {
        return new PurchaseCardCheckpointValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardCheckpointReviewerLengthRule(1000),
                        new PurchaseCardCheckpointInterestRateRangeRule(6.8, 4316.2),
                        new PurchaseCardCheckpointPrincipalRangeRule(2.9, 1340.6),
                        new PurchaseCardCheckpointRequiredCodeRule("purchase card checkpoint needs a value"),
                        new PurchaseCardCheckpointAttemptsRangeRule(1000, 3600),
                        new PurchaseCardCheckpointRequiredReviewerRule("purchase card checkpoint needs a value"))));
    }
}
