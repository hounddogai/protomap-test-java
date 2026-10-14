package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionSlotAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CashPositionSlotAmountRangeRule rule = new CashPositionSlotAmountRangeRule(9.7, 977.8);
        CashPositionSlot item = CashPositionSlots.newCashPositionSlot("x", "y");
        item.setAmount(979.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
