package com.acme.finance.closeops.elimination.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationLedgerRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        EliminationLedgerRequiredPhoneRule rule = new EliminationLedgerRequiredPhoneRule("elimination ledger needs an entry");
        EliminationLedger item = EliminationLedgers.newEliminationLedger("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
