package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachCheckpointWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LimitBreachCheckpointWeightRangeRule rule = new LimitBreachCheckpointWeightRangeRule(7.0, 3452.7);
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("x", "y");
        item.setWeight(3454.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
