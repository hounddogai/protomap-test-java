package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverRecordTest {
    @Test
    void startsInDraft() {
        DriverRecord item = DriverRecords.newDriverRecord("code-969", "name-559");
        assertEquals(DriverRecordStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DriverRecord item = DriverRecords.newDriverRecord("code-969", "name-559");
        try {
            item.moveTo(DriverRecordStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverRecordStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DriverRecord item = DriverRecords.newDriverRecord("code-969", "name-559");
        item.setStatus(DriverRecordStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverRecordStatus.DRAFT), "move");
    }
}
