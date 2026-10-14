package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardScoreRules {
    private PurchaseCardScoreRules() {}

    public static PurchaseCardScoreValidator defaultPurchaseCardScoreValidator() {
        return new PurchaseCardScoreValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardScoreMaximumRangeRule(0.2, 3433.2),
                        new PurchaseCardScoreRequiredDescriptionRule("purchase card score needs this field"),
                        new PurchaseCardScoreExternalRefLengthRule(120),
                        new PurchaseCardScoreAllowedExternalRefRule(new ArrayList<>()),
                        new PurchaseCardScoreEndsAtRangeRule(64, 80))));
    }
}
