package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFundGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackFundGroupCodeLengthRule rule = new FallbackFundGroupCodeLengthRule(3600);
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
