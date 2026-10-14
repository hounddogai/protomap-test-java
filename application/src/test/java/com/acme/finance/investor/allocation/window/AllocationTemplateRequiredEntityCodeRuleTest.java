package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTemplateRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        AllocationTemplateRequiredEntityCodeRule rule = new AllocationTemplateRequiredEntityCodeRule("allocation template needs this field");
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
