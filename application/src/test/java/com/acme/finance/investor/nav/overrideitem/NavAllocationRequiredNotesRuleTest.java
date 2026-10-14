package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavAllocationRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        NavAllocationRequiredNotesRule rule = new NavAllocationRequiredNotesRule("nav allocation needs this field");
        NavAllocation item = NavAllocations.newNavAllocation("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
