package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRecordTest {
    @Test
    void startsInOpen() {
        ContractRecord item = ContractRecords.newContractRecord("code-179", "label-37");
        assertEquals(ContractRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ContractRecord item = ContractRecords.newContractRecord("code-179", "label-37");
        try {
            item.moveTo(ContractRecordStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractRecordStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ContractRecord item = ContractRecords.newContractRecord("code-179", "label-37");
        item.setStatus(ContractRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractRecordStatus.OPEN), "move");
    }
}
