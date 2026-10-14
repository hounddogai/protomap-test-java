package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionQuotaRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ProvisionQuotaRequiredTimezoneRule rule = new ProvisionQuotaRequiredTimezoneRule("provision quota needs this field");
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
