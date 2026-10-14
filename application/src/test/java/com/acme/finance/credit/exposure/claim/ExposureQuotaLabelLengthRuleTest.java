package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureQuotaLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ExposureQuotaLabelLengthRule rule = new ExposureQuotaLabelLengthRule(32);
        ExposureQuota item = ExposureQuotas.newExposureQuota("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
