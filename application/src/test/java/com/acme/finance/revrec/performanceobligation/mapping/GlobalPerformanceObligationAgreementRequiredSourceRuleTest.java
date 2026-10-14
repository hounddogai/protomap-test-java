package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationAgreementRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        GlobalPerformanceObligationAgreementRequiredSourceRule rule = new GlobalPerformanceObligationAgreementRequiredSourceRule(
                "global performance obligation agreement needs this field");
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
