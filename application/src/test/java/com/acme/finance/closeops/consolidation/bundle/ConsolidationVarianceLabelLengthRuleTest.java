package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ConsolidationVarianceLabelLengthRule rule = new ConsolidationVarianceLabelLengthRule(120);
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
