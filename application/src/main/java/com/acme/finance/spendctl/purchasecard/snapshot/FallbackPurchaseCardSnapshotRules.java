package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPurchaseCardSnapshotRules {
    private FallbackPurchaseCardSnapshotRules() {}

    public static FallbackPurchaseCardSnapshotValidator defaultFallbackPurchaseCardSnapshotValidator() {
        return new FallbackPurchaseCardSnapshotValidator(
                new ArrayList<>(List.of(
                        new FallbackPurchaseCardSnapshotTenorDaysRangeRule(32, 1000),
                        new FallbackPurchaseCardSnapshotLabelLengthRule(64),
                        new FallbackPurchaseCardSnapshotCodePrefixRule("ACM"),
                        new FallbackPurchaseCardSnapshotAllowedTimezoneRule(new ArrayList<>(List.of("seasonal", "lenient"))),
                        new FallbackPurchaseCardSnapshotSequenceRangeRule(32, 64),
                        new FallbackPurchaseCardSnapshotRequiredTimezoneRule("fallback purchase card snapshot needs this field"))));
    }
}
