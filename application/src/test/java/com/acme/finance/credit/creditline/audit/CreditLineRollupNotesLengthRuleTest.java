package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRollupNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        CreditLineRollupNotesLengthRule rule = new CreditLineRollupNotesLengthRule(16);
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("x", "y");
        item.setNotes("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
