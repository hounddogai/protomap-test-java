package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPurchaseCardCheckpointRules {
    private SeasonalPurchaseCardCheckpointRules() {}

    public static SeasonalPurchaseCardCheckpointValidator defaultSeasonalPurchaseCardCheckpointValidator() {
        return new SeasonalPurchaseCardCheckpointValidator(
                new ArrayList<>(List.of(
                        new SeasonalPurchaseCardCheckpointContactEmailLengthRule(64),
                        new SeasonalPurchaseCardCheckpointRequiredContactEmailRule(
                                "seasonal purchase card checkpoint needs a value"),
                        new SeasonalPurchaseCardCheckpointAllowedContactEmailRule(
                                new ArrayList<>(List.of("pending", "batched"))),
                        new SeasonalPurchaseCardCheckpointRequiredTitleRule("seasonal purchase card checkpoint needs an entry"),
                        new SeasonalPurchaseCardCheckpointCodePrefixRule("X"))));
    }
}
