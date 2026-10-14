package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAttestationOverrideCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RollingAttestationOverrideCostRangeRule rule = new RollingAttestationOverrideCostRangeRule(4.1, 4543.5);
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("x", "y");
        item.setCost(4545.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
