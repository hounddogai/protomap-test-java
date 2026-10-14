package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNavThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalNavThresholdRequiredCodeRule rule = new GlobalNavThresholdRequiredCodeRule("global nav threshold needs an entry");
        GlobalNavThreshold item = GlobalNavThresholds.newGlobalNavThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
