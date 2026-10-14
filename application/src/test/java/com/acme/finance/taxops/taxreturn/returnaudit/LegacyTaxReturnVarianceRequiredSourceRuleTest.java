package com.acme.finance.taxops.taxreturn.returnaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnVarianceRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        LegacyTaxReturnVarianceRequiredSourceRule rule = new LegacyTaxReturnVarianceRequiredSourceRule("legacy tax return variance needs this field");
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
