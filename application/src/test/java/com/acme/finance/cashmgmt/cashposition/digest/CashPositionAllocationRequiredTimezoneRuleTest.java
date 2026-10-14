package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAllocationRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        CashPositionAllocationRequiredTimezoneRule rule = new CashPositionAllocationRequiredTimezoneRule("cash position allocation needs a value");
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
