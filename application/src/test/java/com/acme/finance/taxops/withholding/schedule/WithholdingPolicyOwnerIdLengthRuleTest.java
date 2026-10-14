package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingPolicyOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        WithholdingPolicyOwnerIdLengthRule rule = new WithholdingPolicyOwnerIdLengthRule(86400);
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
