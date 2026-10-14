package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationProfileRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        ReconciliationProfileRequiredPhoneRule rule = new ReconciliationProfileRequiredPhoneRule("reconciliation profile needs an entry");
        ReconciliationProfile item = ReconciliationProfiles.newReconciliationProfile("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
