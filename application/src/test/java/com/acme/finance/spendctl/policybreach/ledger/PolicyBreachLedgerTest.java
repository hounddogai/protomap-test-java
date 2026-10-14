package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachLedgerTest {
    @Test
    void startsInOpen() {
        PolicyBreachLedger item = PolicyBreachLedgers.newPolicyBreachLedger("code-453", "name-830");
        assertEquals(PolicyBreachLedgerStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PolicyBreachLedger item = PolicyBreachLedgers.newPolicyBreachLedger("code-453", "name-830");
        try {
            item.moveTo(PolicyBreachLedgerStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachLedgerStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PolicyBreachLedger item = PolicyBreachLedgers.newPolicyBreachLedger("code-453", "name-830");
        item.setStatus(PolicyBreachLedgerStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachLedgerStatus.OPEN), "move");
    }
}
