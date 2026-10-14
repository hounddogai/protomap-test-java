package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStatutoryReturnVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedStatutoryReturnVarianceLabelLengthRule rule = new CappedStatutoryReturnVarianceLabelLengthRule(86400);
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
