package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveContractRecordTest {
    @Test
    void startsInCreated() {
        AdaptiveContractRecord item = AdaptiveContractRecords.newAdaptiveContractRecord("code-324", "name-518");
        assertEquals(AdaptiveContractRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AdaptiveContractRecord item = AdaptiveContractRecords.newAdaptiveContractRecord("code-324", "name-518");
        try {
            item.moveTo(AdaptiveContractRecordStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveContractRecordStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveContractRecord item = AdaptiveContractRecords.newAdaptiveContractRecord("code-324", "name-518");
        item.setStatus(AdaptiveContractRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveContractRecordStatus.CREATED), "move");
    }
}
