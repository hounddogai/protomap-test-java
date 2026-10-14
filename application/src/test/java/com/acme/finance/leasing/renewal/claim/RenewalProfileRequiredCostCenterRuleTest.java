package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalProfileRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        RenewalProfileRequiredCostCenterRule rule = new RenewalProfileRequiredCostCenterRule("renewal profile needs an entry");
        RenewalProfile item = RenewalProfiles.newRenewalProfile("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
