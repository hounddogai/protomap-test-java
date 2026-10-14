package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFundTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyFundTargetRequiredLabelRule rule = new LegacyFundTargetRequiredLabelRule("legacy fund target needs a value");
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
