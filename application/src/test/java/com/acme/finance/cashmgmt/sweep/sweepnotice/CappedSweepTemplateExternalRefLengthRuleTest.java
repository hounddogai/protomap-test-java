package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedSweepTemplateExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        CappedSweepTemplateExternalRefLengthRule rule = new CappedSweepTemplateExternalRefLengthRule(1000);
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("x", "y");
        item.setExternalRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
