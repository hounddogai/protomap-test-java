package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateAllocationRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        FallbackTemplateAllocationRequiredNotesRule rule = new FallbackTemplateAllocationRequiredNotesRule("fallback template allocation needs an entry");
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
