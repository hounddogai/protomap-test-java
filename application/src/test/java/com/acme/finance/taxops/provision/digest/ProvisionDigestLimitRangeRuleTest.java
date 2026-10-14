package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionDigestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ProvisionDigestLimitRangeRule rule = new ProvisionDigestLimitRangeRule(16, 1000);
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
