package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingPolicyRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        WithholdingPolicyRequiredOwnerIdRule rule = new WithholdingPolicyRequiredOwnerIdRule("withholding policy needs this field");
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
