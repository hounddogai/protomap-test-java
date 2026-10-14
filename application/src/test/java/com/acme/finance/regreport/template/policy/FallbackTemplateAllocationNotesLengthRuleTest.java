package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateAllocationNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        FallbackTemplateAllocationNotesLengthRule rule = new FallbackTemplateAllocationNotesLengthRule(255);
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("x", "y");
        item.setNotes("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
