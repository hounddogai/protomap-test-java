package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNexusLedgerRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        ScheduledNexusLedgerRequiredPhoneRule rule = new ScheduledNexusLedgerRequiredPhoneRule("scheduled nexus ledger needs a value");
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
