package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnRecordTest {
    @Test
    void startsInOpen() {
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("code-175", "name-562");
        assertEquals(StatutoryReturnRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("code-175", "name-562");
        try {
            item.moveTo(StatutoryReturnRecordStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnRecordStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("code-175", "name-562");
        item.setStatus(StatutoryReturnRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnRecordStatus.OPEN), "move");
    }
}
