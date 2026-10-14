package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DefaultTaxLotVarianceRequiredLabelRule rule = new DefaultTaxLotVarianceRequiredLabelRule("default tax lot variance needs an entry");
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
