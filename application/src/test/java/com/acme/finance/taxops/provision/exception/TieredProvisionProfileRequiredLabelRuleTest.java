package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredProvisionProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredProvisionProfileRequiredLabelRule rule = new TieredProvisionProfileRequiredLabelRule("tiered provision profile needs a value");
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
