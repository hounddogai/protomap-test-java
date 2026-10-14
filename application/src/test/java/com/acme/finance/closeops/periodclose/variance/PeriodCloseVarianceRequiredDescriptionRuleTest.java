package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseVarianceRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PeriodCloseVarianceRequiredDescriptionRule rule = new PeriodCloseVarianceRequiredDescriptionRule("period close variance needs this field");
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
