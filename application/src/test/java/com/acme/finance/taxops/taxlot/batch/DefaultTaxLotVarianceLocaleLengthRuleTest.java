package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotVarianceLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        DefaultTaxLotVarianceLocaleLengthRule rule = new DefaultTaxLotVarianceLocaleLengthRule(255);
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("x", "y");
        item.setLocale("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
