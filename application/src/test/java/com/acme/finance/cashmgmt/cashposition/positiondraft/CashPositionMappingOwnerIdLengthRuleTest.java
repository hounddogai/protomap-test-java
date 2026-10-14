package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionMappingOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        CashPositionMappingOwnerIdLengthRule rule = new CashPositionMappingOwnerIdLengthRule(80);
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("x", "y");
        item.setOwnerId("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
