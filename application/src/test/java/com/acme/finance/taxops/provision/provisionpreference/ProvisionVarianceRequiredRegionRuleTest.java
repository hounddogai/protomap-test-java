package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionVarianceRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        ProvisionVarianceRequiredRegionRule rule = new ProvisionVarianceRequiredRegionRule("provision variance needs an entry");
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
