package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnThresholdRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        TaxReturnThresholdRequiredNotesRule rule = new TaxReturnThresholdRequiredNotesRule("tax return threshold needs an entry");
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
