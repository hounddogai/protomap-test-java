package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LimitBreachBatchRequiredCodeRule rule = new LimitBreachBatchRequiredCodeRule("limit breach batch needs a value");
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
