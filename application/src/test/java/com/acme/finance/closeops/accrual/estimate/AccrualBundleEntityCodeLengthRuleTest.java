package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBundleEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        AccrualBundleEntityCodeLengthRule rule = new AccrualBundleEntityCodeLengthRule(1000);
        AccrualBundle item = AccrualBundles.newAccrualBundle("x", "y");
        item.setEntityCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
