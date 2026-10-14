package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionRollupCodeLengthRule rule = new CashPositionRollupCodeLengthRule(86400);
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
