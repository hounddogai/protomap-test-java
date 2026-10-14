package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTargetRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        RenewalTargetRequiredNotesRule rule = new RenewalTargetRequiredNotesRule("renewal target needs an entry");
        RenewalTarget item = RenewalTargets.newRenewalTarget("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
