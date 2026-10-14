package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCapitalCallEstimateRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        RollingCapitalCallEstimateRequiredNotesRule rule = new RollingCapitalCallEstimateRequiredNotesRule("rolling capital call estimate needs an entry");
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
