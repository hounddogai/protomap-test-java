package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredNavThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredNavThresholdRequiredNameRule rule = new TieredNavThresholdRequiredNameRule("tiered nav threshold needs an entry");
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
