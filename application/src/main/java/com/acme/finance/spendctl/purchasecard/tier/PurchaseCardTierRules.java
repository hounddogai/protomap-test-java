package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardTierRules {
    private PurchaseCardTierRules() {}

    public static PurchaseCardTierValidator defaultPurchaseCardTierValidator() {
        return new PurchaseCardTierValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardTierApprovalLimitRangeRule(6.1, 3784.1),
                        new PurchaseCardTierRequiredTitleRule("purchase card tier needs this field"),
                        new PurchaseCardTierCodePrefixRule("OPS"),
                        new PurchaseCardTierTitleLengthRule(32))));
    }
}
