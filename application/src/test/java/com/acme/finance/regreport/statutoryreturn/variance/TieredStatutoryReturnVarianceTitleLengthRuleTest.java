package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnVarianceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredStatutoryReturnVarianceTitleLengthRule rule = new TieredStatutoryReturnVarianceTitleLengthRule(255);
        TieredStatutoryReturnVariance item = TieredStatutoryReturnVariances.newTieredStatutoryReturnVariance("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
