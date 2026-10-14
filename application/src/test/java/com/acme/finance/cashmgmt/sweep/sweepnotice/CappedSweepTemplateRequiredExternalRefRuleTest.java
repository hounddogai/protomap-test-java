package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedSweepTemplateRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        CappedSweepTemplateRequiredExternalRefRule rule = new CappedSweepTemplateRequiredExternalRefRule("capped sweep template needs this field");
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
