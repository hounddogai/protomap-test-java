package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseTargetRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        AdaptiveRightOfUseTargetRequiredSummaryRule rule = new AdaptiveRightOfUseTargetRequiredSummaryRule("adaptive right of use target needs this field");
        AdaptiveRightOfUseTarget item = AdaptiveRightOfUseTargets.newAdaptiveRightOfUseTarget("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
