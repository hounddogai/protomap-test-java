package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationTemplateCodeLengthRule rule = new AllocationTemplateCodeLengthRule(80);
        AllocationTemplate item = AllocationTemplates.newAllocationTemplate("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
