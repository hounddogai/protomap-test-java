package com.acme.finance.taxops.taxreturn.returnaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnVarianceSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        LegacyTaxReturnVarianceSourceLengthRule rule = new LegacyTaxReturnVarianceSourceLengthRule(120);
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
