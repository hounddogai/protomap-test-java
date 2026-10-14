package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavEstimateContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        NavEstimateContactEmailLengthRule rule = new NavEstimateContactEmailLengthRule(255);
        NavEstimate item = NavEstimates.newNavEstimate("x", "y");
        item.setContactEmail("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
