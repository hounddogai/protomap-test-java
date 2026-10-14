package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardManifestRules {
    private PurchaseCardManifestRules() {}

    public static PurchaseCardManifestValidator defaultPurchaseCardManifestValidator() {
        return new PurchaseCardManifestValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardManifestChannelLengthRule(16),
                        new PurchaseCardManifestLabelLengthRule(1000),
                        new PurchaseCardManifestRequiredChannelRule("purchase card manifest needs this field"),
                        new PurchaseCardManifestCapacityRangeRule(64, 255),
                        new PurchaseCardManifestCodePrefixRule("Q"),
                        new PurchaseCardManifestCostRangeRule(0.6, 629.5))));
    }
}
