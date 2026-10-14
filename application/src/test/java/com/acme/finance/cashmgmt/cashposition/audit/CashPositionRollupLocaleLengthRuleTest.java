package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRollupLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        CashPositionRollupLocaleLengthRule rule = new CashPositionRollupLocaleLengthRule(1000);
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("x", "y");
        item.setLocale("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
