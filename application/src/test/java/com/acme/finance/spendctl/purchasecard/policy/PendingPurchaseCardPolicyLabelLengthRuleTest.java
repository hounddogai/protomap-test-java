package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPurchaseCardPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingPurchaseCardPolicyLabelLengthRule rule = new PendingPurchaseCardPolicyLabelLengthRule(255);
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
