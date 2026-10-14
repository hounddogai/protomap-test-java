package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalPerformanceObligationAgreementRequiredLabelRule rule = new GlobalPerformanceObligationAgreementRequiredLabelRule(
                "global performance obligation agreement needs a value");
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
