package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AllocationTemplateRequiredTitleRule rule = new AllocationTemplateRequiredTitleRule("allocation template needs a value");
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
