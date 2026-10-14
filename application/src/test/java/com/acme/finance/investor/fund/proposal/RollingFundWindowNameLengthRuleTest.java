package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFundWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingFundWindowNameLengthRule rule = new RollingFundWindowNameLengthRule(86400);
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
