package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionQuotaNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ProvisionQuotaNotesLengthRule rule = new ProvisionQuotaNotesLengthRule(64);
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
