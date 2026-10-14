package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualBaselineCodeLengthRule rule = new AccrualBaselineCodeLengthRule(1000);
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
