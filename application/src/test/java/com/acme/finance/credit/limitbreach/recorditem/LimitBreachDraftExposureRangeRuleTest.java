package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachDraftExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LimitBreachDraftExposureRangeRule rule = new LimitBreachDraftExposureRangeRule(9.7, 4604.4);
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("x", "y");
        item.setExposure(4605.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
