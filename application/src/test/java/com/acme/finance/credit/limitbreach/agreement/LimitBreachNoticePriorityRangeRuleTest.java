package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachNoticePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        LimitBreachNoticePriorityRangeRule rule = new LimitBreachNoticePriorityRangeRule(64, 1000);
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
