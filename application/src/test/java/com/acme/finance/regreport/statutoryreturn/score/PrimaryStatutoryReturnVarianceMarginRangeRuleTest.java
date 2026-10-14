package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnVarianceMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PrimaryStatutoryReturnVarianceMarginRangeRule rule = new PrimaryStatutoryReturnVarianceMarginRangeRule(0.3, 2509.5);
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("x", "y");
        item.setMargin(2511.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
