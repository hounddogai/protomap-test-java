package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantManifestCodeLengthRule rule = new CovenantManifestCodeLengthRule(3600);
        CovenantManifest item = CovenantManifests.newCovenantManifest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
