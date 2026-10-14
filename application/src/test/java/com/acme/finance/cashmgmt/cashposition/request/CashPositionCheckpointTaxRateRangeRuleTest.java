package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionCheckpointTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        CashPositionCheckpointTaxRateRangeRule rule = new CashPositionCheckpointTaxRateRangeRule(3.3, 4794.6);
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("x", "y");
        item.setTaxRate(4796.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
