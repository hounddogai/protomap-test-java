package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReconciliationDigestContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        DefaultReconciliationDigestContactEmailLengthRule rule = new DefaultReconciliationDigestContactEmailLengthRule(16);
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("x", "y");
        item.setContactEmail("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
