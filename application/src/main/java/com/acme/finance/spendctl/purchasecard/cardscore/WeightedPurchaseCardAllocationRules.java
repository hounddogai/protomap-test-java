package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPurchaseCardAllocationRules {
    private WeightedPurchaseCardAllocationRules() {}

    public static WeightedPurchaseCardAllocationValidator defaultWeightedPurchaseCardAllocationValidator() {
        return new WeightedPurchaseCardAllocationValidator(
                new ArrayList<>(List.of(
                        new WeightedPurchaseCardAllocationCodePrefixRule("Q"),
                        new WeightedPurchaseCardAllocationRequiredCodeRule("weighted purchase card allocation needs an entry"),
                        new WeightedPurchaseCardAllocationCodeLengthRule(32))));
    }
}
