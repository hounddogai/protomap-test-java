package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantManifestMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        CovenantManifestMaximumRangeRule rule = new CovenantManifestMaximumRangeRule(3.2, 3548.9);
        CovenantManifest item = CovenantManifests.newCovenantManifest("x", "y");
        item.setMaximum(3550.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
