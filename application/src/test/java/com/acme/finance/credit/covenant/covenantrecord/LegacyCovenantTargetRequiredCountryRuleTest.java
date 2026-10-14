package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCovenantTargetRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        LegacyCovenantTargetRequiredCountryRule rule = new LegacyCovenantTargetRequiredCountryRule("legacy covenant target needs a value");
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
