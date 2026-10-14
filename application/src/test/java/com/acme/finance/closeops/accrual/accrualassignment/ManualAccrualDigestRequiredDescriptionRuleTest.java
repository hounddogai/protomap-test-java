package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAccrualDigestRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ManualAccrualDigestRequiredDescriptionRule rule = new ManualAccrualDigestRequiredDescriptionRule("manual accrual digest needs a value");
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
