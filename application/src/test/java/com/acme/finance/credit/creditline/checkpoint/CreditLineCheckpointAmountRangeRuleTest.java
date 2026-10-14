package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineCheckpointAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CreditLineCheckpointAmountRangeRule rule = new CreditLineCheckpointAmountRangeRule(2.5, 4066.3);
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("x", "y");
        item.setAmount(4067.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
