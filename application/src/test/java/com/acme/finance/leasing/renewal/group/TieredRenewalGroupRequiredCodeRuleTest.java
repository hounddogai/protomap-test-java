package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRenewalGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredRenewalGroupRequiredCodeRule rule = new TieredRenewalGroupRequiredCodeRule("tiered renewal group needs an entry");
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
