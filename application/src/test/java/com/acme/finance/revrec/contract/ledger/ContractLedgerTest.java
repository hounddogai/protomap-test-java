package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractLedgerTest {
    @Test
    void startsInPlanned() {
        ContractLedger item = ContractLedgers.newContractLedger("code-148", "title-323");
        assertEquals(ContractLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ContractLedger item = ContractLedgers.newContractLedger("code-148", "title-323");
        try {
            item.moveTo(ContractLedgerStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractLedgerStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ContractLedger item = ContractLedgers.newContractLedger("code-148", "title-323");
        item.setStatus(ContractLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractLedgerStatus.PLANNED), "move");
    }
}
