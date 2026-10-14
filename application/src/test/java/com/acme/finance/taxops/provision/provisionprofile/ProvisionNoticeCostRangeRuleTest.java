package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionNoticeCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        ProvisionNoticeCostRangeRule rule = new ProvisionNoticeCostRangeRule(3.8, 2893.9);
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("x", "y");
        item.setCost(2895.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
