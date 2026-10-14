package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationAgreementRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LenientPerformanceObligationAgreementRevisionRangeRule rule = new LenientPerformanceObligationAgreementRevisionRangeRule(80, 80);
        LenientPerformanceObligationAgreement item = LenientPerformanceObligationAgreements.newLenientPerformanceObligationAgreement("x", "y");
        item.setRevision(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
