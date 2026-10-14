package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUsePolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RightOfUsePolicyCodeLengthRule rule = new RightOfUsePolicyCodeLengthRule(3600);
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
