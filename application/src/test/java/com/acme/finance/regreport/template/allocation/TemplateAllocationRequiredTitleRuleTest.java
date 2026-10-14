package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAllocationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateAllocationRequiredTitleRule rule = new TemplateAllocationRequiredTitleRule("template allocation needs a value");
        TemplateAllocation item = TemplateAllocations.newTemplateAllocation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
