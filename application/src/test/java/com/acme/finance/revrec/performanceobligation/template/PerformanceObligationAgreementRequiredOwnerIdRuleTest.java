package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAgreementRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PerformanceObligationAgreementRequiredOwnerIdRule rule = new PerformanceObligationAgreementRequiredOwnerIdRule("performance obligation agreement needs an entry");
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
