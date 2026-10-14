package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTaxReturnSlotMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        CappedTaxReturnSlotMaximumRangeRule rule = new CappedTaxReturnSlotMaximumRangeRule(6.8, 2897.8);
        CappedTaxReturnSlot item = CappedTaxReturnSlots.newCappedTaxReturnSlot("x", "y");
        item.setMaximum(2899.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
