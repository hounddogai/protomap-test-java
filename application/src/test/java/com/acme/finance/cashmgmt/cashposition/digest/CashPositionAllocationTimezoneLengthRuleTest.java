package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAllocationTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        CashPositionAllocationTimezoneLengthRule rule = new CashPositionAllocationTimezoneLengthRule(1000);
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("x", "y");
        item.setTimezone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
