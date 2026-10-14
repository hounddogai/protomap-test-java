package com.acme.finance.taxops.taxreturn.returnaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnVarianceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyTaxReturnVarianceNameLengthRule rule = new LegacyTaxReturnVarianceNameLengthRule(1000);
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
