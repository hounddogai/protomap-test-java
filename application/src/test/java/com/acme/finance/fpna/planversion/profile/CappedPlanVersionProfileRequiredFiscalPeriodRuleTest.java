package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPlanVersionProfileRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        CappedPlanVersionProfileRequiredFiscalPeriodRule rule = new CappedPlanVersionProfileRequiredFiscalPeriodRule("capped plan version profile needs a value");
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
