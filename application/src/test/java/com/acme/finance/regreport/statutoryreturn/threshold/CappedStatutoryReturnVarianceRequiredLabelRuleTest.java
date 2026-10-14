package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStatutoryReturnVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedStatutoryReturnVarianceRequiredLabelRule rule = new CappedStatutoryReturnVarianceRequiredLabelRule("capped statutory return variance needs a value");
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
