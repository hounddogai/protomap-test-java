package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTierRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        CreditLineTierRequiredNotesRule rule = new CreditLineTierRequiredNotesRule("credit line tier needs an entry");
        CreditLineTier item = CreditLineTiers.newCreditLineTier("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
