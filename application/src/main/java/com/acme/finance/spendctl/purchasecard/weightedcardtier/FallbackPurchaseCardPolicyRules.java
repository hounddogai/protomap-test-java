package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPurchaseCardPolicyRules {
    private FallbackPurchaseCardPolicyRules() {}

    public static FallbackPurchaseCardPolicyValidator defaultFallbackPurchaseCardPolicyValidator() {
        return new FallbackPurchaseCardPolicyValidator(
                new ArrayList<>(List.of(
                        new FallbackPurchaseCardPolicyValueDateRangeRule(255, 1000),
                        new FallbackPurchaseCardPolicyRequiredCodeRule("fallback purchase card policy needs an entry"),
                        new FallbackPurchaseCardPolicyCostRangeRule(6.2, 4869.5))));
    }
}
