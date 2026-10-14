package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRollupRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        CashPositionRollupRequiredLocaleRule rule = new CashPositionRollupRequiredLocaleRule("cash position rollup needs an entry");
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
