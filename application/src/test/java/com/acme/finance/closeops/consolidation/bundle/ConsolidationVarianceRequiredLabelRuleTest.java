package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ConsolidationVarianceRequiredLabelRule rule = new ConsolidationVarianceRequiredLabelRule("consolidation variance needs this field");
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
