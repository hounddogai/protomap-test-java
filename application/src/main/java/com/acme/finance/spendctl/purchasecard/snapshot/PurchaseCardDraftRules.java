package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardDraftRules {
    private PurchaseCardDraftRules() {}

    public static PurchaseCardDraftValidator defaultPurchaseCardDraftValidator() {
        return new PurchaseCardDraftValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardDraftAllowedLabelRule(new ArrayList<>(List.of("legacy"))),
                        new PurchaseCardDraftCreatedAtRangeRule(64, 255),
                        new PurchaseCardDraftWeightRangeRule(8.1, 3685.3),
                        new PurchaseCardDraftCodePrefixRule("REF"),
                        new PurchaseCardDraftLabelLengthRule(16),
                        new PurchaseCardDraftValueDateRangeRule(64, 3600))));
    }
}
