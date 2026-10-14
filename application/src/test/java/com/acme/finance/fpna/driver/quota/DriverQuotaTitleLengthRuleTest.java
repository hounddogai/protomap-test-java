package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverQuotaTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DriverQuotaTitleLengthRule rule = new DriverQuotaTitleLengthRule(32);
        DriverQuota item = DriverQuotas.newDriverQuota("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
