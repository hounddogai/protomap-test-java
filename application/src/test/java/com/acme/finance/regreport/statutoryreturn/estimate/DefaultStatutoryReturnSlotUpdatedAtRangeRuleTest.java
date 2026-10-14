package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSlotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        DefaultStatutoryReturnSlotUpdatedAtRangeRule rule = new DefaultStatutoryReturnSlotUpdatedAtRangeRule(32, 3600);
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
