package com.acme.finance.fpna.scenario.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackScenarioTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackScenarioTemplateRequiredTitleRule rule = new FallbackScenarioTemplateRequiredTitleRule("fallback scenario template needs a value");
        FallbackScenarioTemplate item = FallbackScenarioTemplates.newFallbackScenarioTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
