package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackReconciliationRequestRequiredCodeRule rule = new FallbackReconciliationRequestRequiredCodeRule("fallback reconciliation request needs a value");
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
