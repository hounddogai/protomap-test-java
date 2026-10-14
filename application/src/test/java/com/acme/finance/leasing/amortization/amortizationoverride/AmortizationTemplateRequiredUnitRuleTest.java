package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTemplateRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        AmortizationTemplateRequiredUnitRule rule = new AmortizationTemplateRequiredUnitRule("amortization template needs an entry");
        AmortizationTemplate item = AmortizationTemplates.newAmortizationTemplate("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
