package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionQuotaTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        ProvisionQuotaTimezoneLengthRule rule = new ProvisionQuotaTimezoneLengthRule(80);
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("x", "y");
        item.setTimezone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
