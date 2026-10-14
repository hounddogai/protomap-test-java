package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnThresholdLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TaxReturnThresholdLabelLengthRule rule = new TaxReturnThresholdLabelLengthRule(80);
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
