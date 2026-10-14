package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardRuleRules {
    private PurchaseCardRuleRules() {}

    public static PurchaseCardRuleValidator defaultPurchaseCardRuleValidator() {
        return new PurchaseCardRuleValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardRuleGlAccountLengthRule(80),
                        new PurchaseCardRuleApprovedGuardRule(7.4),
                        new PurchaseCardRuleRequiredTitleRule("purchase card rule needs this field"),
                        new PurchaseCardRuleRequiredGlAccountRule("purchase card rule needs a value"))));
    }
}
