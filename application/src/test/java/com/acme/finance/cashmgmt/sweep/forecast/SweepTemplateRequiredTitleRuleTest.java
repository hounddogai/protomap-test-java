package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SweepTemplateRequiredTitleRule rule = new SweepTemplateRequiredTitleRule("sweep template needs an entry");
        SweepTemplate item = SweepTemplates.newSweepTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
