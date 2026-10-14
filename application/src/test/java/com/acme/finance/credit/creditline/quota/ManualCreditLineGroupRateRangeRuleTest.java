package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCreditLineGroupRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ManualCreditLineGroupRateRangeRule rule = new ManualCreditLineGroupRateRangeRule(1.6, 4767.5);
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("x", "y");
        item.setRate(4769.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
