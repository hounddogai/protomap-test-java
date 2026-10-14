package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultReconciliationDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultReconciliationDigestRequiredTitleRule rule = new DefaultReconciliationDigestRequiredTitleRule("default reconciliation digest needs an entry");
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
