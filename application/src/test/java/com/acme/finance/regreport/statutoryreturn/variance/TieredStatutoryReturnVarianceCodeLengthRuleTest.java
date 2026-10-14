package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredStatutoryReturnVarianceCodeLengthRule rule = new TieredStatutoryReturnVarianceCodeLengthRule(64);
        TieredStatutoryReturnVariance item = TieredStatutoryReturnVariances.newTieredStatutoryReturnVariance("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
