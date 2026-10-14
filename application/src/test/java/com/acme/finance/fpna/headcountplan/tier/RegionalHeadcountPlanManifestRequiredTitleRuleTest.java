package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalHeadcountPlanManifestRequiredTitleRule rule = new RegionalHeadcountPlanManifestRequiredTitleRule("regional headcount plan manifest needs an entry");
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
