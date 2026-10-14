package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TaxReturnThresholdRequiredLabelRule rule = new TaxReturnThresholdRequiredLabelRule("tax return threshold needs this field");
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
