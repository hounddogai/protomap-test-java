package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseThresholdRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        PeriodCloseThresholdRequiredCurrencyRule rule = new PeriodCloseThresholdRequiredCurrencyRule("period close threshold needs a value");
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
