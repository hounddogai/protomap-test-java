package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationTierCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        AttestationTierCostRangeRule rule = new AttestationTierCostRangeRule(5.1, 2355.0);
        AttestationTier item = AttestationTiers.newAttestationTier("x", "y");
        item.setCost(2356.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
