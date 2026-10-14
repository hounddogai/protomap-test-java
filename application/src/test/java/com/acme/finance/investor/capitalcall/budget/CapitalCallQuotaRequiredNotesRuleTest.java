package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallQuotaRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        CapitalCallQuotaRequiredNotesRule rule = new CapitalCallQuotaRequiredNotesRule("capital call quota needs an entry");
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
