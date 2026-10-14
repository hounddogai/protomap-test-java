package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionWindowRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        PlanVersionWindowRequiredCountryRule rule = new PlanVersionWindowRequiredCountryRule("plan version window needs an entry");
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
