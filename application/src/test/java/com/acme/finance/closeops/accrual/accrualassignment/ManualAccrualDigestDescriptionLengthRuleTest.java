package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAccrualDigestDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ManualAccrualDigestDescriptionLengthRule rule = new ManualAccrualDigestDescriptionLengthRule(255);
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("x", "y");
        item.setDescription("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
