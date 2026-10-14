package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFundWindowFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RollingFundWindowFloorValueRangeRule rule = new RollingFundWindowFloorValueRangeRule(6.8, 1621.8);
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("x", "y");
        item.setFloorValue(1623.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
