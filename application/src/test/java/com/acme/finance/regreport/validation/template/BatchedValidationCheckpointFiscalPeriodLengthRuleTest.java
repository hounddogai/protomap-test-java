package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedValidationCheckpointFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        BatchedValidationCheckpointFiscalPeriodLengthRule rule = new BatchedValidationCheckpointFiscalPeriodLengthRule(64);
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("x", "y");
        item.setFiscalPeriod("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
