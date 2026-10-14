package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredProvisionProfileAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        TieredProvisionProfileAttemptsRangeRule rule = new TieredProvisionProfileAttemptsRangeRule(16, 86400);
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
