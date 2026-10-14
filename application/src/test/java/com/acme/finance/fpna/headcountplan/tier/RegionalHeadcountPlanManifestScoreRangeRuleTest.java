package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanManifestScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RegionalHeadcountPlanManifestScoreRangeRule rule = new RegionalHeadcountPlanManifestScoreRangeRule(7.5, 1486.9);
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("x", "y");
        item.setScore(1488.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
