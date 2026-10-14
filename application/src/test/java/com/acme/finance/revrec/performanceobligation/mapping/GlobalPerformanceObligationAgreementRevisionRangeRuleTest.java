package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationAgreementRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        GlobalPerformanceObligationAgreementRevisionRangeRule rule = new GlobalPerformanceObligationAgreementRevisionRangeRule(255, 86400);
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
