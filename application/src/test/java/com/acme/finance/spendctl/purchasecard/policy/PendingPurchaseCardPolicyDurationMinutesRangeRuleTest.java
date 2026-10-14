package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPurchaseCardPolicyDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PendingPurchaseCardPolicyDurationMinutesRangeRule rule = new PendingPurchaseCardPolicyDurationMinutesRangeRule(64, 80);
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
