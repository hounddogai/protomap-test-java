package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSlotApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        DefaultStatutoryReturnSlotApprovalLimitRangeRule rule = new DefaultStatutoryReturnSlotApprovalLimitRangeRule(4.4, 2240.0);
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("x", "y");
        item.setApprovalLimit(2241.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
