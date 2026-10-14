package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PrimaryLimitBreachCheckpointTaxRateRangeRule rule = new PrimaryLimitBreachCheckpointTaxRateRangeRule(8.4, 866.6);
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("x", "y");
        item.setTaxRate(868.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
