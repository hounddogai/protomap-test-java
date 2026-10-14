package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultTaxLotVarianceRequiredCodeRule rule = new DefaultTaxLotVarianceRequiredCodeRule("default tax lot variance needs a value");
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
