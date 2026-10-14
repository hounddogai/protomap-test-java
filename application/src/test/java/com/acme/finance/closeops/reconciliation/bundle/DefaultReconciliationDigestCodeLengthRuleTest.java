package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReconciliationDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultReconciliationDigestCodeLengthRule rule = new DefaultReconciliationDigestCodeLengthRule(32);
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
