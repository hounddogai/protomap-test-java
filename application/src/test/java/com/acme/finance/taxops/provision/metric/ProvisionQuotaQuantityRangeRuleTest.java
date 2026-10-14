package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionQuotaQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ProvisionQuotaQuantityRangeRule rule = new ProvisionQuotaQuantityRangeRule(120, 86400);
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
