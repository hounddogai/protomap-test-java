package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionCheckpointCodeLengthRule rule = new CashPositionCheckpointCodeLengthRule(80);
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
