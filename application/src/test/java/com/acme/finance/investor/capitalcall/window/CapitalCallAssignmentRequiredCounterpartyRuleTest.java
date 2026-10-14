package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallAssignmentRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        CapitalCallAssignmentRequiredCounterpartyRule rule = new CapitalCallAssignmentRequiredCounterpartyRule("capital call assignment needs an entry");
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
