package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNavThresholdRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        GlobalNavThresholdRequiredExternalRefRule rule = new GlobalNavThresholdRequiredExternalRefRule("global nav threshold needs a value");
        GlobalNavThreshold item = GlobalNavThresholds.newGlobalNavThreshold("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
