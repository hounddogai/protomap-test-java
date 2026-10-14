package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionBaselineCodeLengthRule rule = new CashPositionBaselineCodeLengthRule(86400);
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
