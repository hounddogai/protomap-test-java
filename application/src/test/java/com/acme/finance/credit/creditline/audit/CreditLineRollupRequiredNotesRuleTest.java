package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRollupRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        CreditLineRollupRequiredNotesRule rule = new CreditLineRollupRequiredNotesRule("credit line rollup needs this field");
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
