package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverRecordTest {
    @Test
    void startsInCreated() {
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("code-530", "label-983");
        assertEquals(GlobalDriverRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("code-530", "label-983");
        try {
            item.moveTo(GlobalDriverRecordStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDriverRecordStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("code-530", "label-983");
        item.setStatus(GlobalDriverRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDriverRecordStatus.CREATED), "move");
    }
}
