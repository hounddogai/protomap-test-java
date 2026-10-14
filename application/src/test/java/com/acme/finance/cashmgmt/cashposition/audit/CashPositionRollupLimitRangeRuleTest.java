package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRollupLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        CashPositionRollupLimitRangeRule rule = new CashPositionRollupLimitRangeRule(1000, 3600);
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
