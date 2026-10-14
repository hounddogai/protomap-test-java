package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavEstimateRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        NavEstimateRequiredPhoneRule rule = new NavEstimateRequiredPhoneRule("nav estimate needs a value");
        NavEstimate item = NavEstimates.newNavEstimate("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
