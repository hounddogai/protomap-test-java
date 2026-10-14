package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalHeadcountPlanManifestCodeLengthRule rule = new RegionalHeadcountPlanManifestCodeLengthRule(3600);
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
