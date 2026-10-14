package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionVarianceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ProvisionVarianceRequiredTitleRule rule = new ProvisionVarianceRequiredTitleRule("provision variance needs this field");
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
