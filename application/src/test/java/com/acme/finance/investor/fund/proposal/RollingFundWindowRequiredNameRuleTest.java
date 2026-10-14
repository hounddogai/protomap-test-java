package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFundWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingFundWindowRequiredNameRule rule = new RollingFundWindowRequiredNameRule("rolling fund window needs a value");
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
