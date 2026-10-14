package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavEstimateRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        NavEstimateRequiredContactEmailRule rule = new NavEstimateRequiredContactEmailRule("nav estimate needs an entry");
        NavEstimate item = NavEstimates.newNavEstimate("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
