package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTaxReturnSlotRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        CappedTaxReturnSlotRateRangeRule rule = new CappedTaxReturnSlotRateRangeRule(8.1, 3596.8);
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("x", "y");
        item.setRate(3598.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
