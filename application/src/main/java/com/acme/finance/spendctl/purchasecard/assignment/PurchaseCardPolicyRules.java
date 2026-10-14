package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardPolicyRules {
    private PurchaseCardPolicyRules() {}

    public static PurchaseCardPolicyValidator defaultPurchaseCardPolicyValidator() {
        return new PurchaseCardPolicyValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardPolicyRequiredCategoryRule("purchase card policy needs an entry"),
                        new PurchaseCardPolicyCategoryLengthRule(16),
                        new PurchaseCardPolicyBatchSizeRangeRule(1000, 3600),
                        new PurchaseCardPolicyCodePrefixRule("Q"),
                        new PurchaseCardPolicyRequiredCodeRule("purchase card policy needs an entry"),
                        new PurchaseCardPolicySequenceRangeRule(16, 16))));
    }
}
