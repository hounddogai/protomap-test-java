package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPurchaseCardPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingPurchaseCardPolicyCodeLengthRule rule = new PendingPurchaseCardPolicyCodeLengthRule(32);
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
