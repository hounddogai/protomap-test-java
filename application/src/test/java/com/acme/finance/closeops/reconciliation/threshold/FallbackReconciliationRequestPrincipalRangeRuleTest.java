package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        FallbackReconciliationRequestPrincipalRangeRule rule = new FallbackReconciliationRequestPrincipalRangeRule(5.9, 2680.3);
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("x", "y");
        item.setPrincipal(2681.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
