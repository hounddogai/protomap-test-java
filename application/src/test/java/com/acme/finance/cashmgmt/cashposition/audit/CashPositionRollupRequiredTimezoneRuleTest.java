package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRollupRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        CashPositionRollupRequiredTimezoneRule rule = new CashPositionRollupRequiredTimezoneRule("cash position rollup needs this field");
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
