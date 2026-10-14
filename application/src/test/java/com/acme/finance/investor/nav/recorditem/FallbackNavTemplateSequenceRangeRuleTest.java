package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNavTemplateSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        FallbackNavTemplateSequenceRangeRule rule = new FallbackNavTemplateSequenceRangeRule(32, 64);
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("x", "y");
        item.setSequence(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
