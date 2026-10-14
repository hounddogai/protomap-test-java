package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionBaselineOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        CashPositionBaselineOwnerIdLengthRule rule = new CashPositionBaselineOwnerIdLengthRule(3600);
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
