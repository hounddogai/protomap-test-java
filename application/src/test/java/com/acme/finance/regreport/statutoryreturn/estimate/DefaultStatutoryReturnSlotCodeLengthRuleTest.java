package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultStatutoryReturnSlotCodeLengthRule rule = new DefaultStatutoryReturnSlotCodeLengthRule(86400);
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
