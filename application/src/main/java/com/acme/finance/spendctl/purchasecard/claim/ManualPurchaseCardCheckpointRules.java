package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public final class ManualPurchaseCardCheckpointRules {
    private ManualPurchaseCardCheckpointRules() {}

    public static ManualPurchaseCardCheckpointValidator defaultManualPurchaseCardCheckpointValidator() {
        return new ManualPurchaseCardCheckpointValidator(
                new ArrayList<>(List.of(
                        new ManualPurchaseCardCheckpointTitleLengthRule(80),
                        new ManualPurchaseCardCheckpointTimezoneLengthRule(3600),
                        new ManualPurchaseCardCheckpointCodePrefixRule("ACM"),
                        new ManualPurchaseCardCheckpointRequiredTitleRule("manual purchase card checkpoint needs an entry"))));
    }
}
