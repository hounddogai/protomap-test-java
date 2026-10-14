package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionRollupRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        LegacyPlanVersionRollupRequiredChannelRule rule = new LegacyPlanVersionRollupRequiredChannelRule("legacy plan version rollup needs this field");
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
