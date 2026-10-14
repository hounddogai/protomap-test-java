package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRollupThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CreditLineRollupThresholdRangeRule rule = new CreditLineRollupThresholdRangeRule(7.6, 3819.7);
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("x", "y");
        item.setThreshold(3821.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
