package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredNexusProfilePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        TieredNexusProfilePrincipalRangeRule rule = new TieredNexusProfilePrincipalRangeRule(3.9, 2433.4);
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("x", "y");
        item.setPrincipal(2434.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
