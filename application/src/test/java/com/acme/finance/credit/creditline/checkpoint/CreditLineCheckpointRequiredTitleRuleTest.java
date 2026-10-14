package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CreditLineCheckpointRequiredTitleRule rule = new CreditLineCheckpointRequiredTitleRule("credit line checkpoint needs this field");
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
