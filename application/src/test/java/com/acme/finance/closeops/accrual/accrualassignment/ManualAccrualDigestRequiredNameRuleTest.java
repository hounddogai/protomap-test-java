package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAccrualDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualAccrualDigestRequiredNameRule rule = new ManualAccrualDigestRequiredNameRule("manual accrual digest needs a value");
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
