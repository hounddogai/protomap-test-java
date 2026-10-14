package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTierRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        AmortizationTierRequiredDescriptionRule rule = new AmortizationTierRequiredDescriptionRule("amortization tier needs an entry");
        AmortizationTier item = AmortizationTiers.newAmortizationTier("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
