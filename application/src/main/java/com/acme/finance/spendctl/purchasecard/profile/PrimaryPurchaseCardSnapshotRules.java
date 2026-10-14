package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPurchaseCardSnapshotRules {
    private PrimaryPurchaseCardSnapshotRules() {}

    public static PrimaryPurchaseCardSnapshotValidator defaultPrimaryPurchaseCardSnapshotValidator() {
        return new PrimaryPurchaseCardSnapshotValidator(
                new ArrayList<>(List.of(
                        new PrimaryPurchaseCardSnapshotRequiredNameRule("primary purchase card snapshot needs this field"),
                        new PrimaryPurchaseCardSnapshotNameLengthRule(16),
                        new PrimaryPurchaseCardSnapshotCodeLengthRule(16),
                        new PrimaryPurchaseCardSnapshotCodePrefixRule("ACM"),
                        new PrimaryPurchaseCardSnapshotRequiredCodeRule("primary purchase card snapshot needs this field"))));
    }
}
