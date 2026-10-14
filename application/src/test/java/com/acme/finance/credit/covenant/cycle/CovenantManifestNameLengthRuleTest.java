package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CovenantManifestNameLengthRule rule = new CovenantManifestNameLengthRule(32);
        CovenantManifest item = CovenantManifests.newCovenantManifest("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
