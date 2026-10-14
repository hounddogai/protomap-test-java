package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAmortizationRecordTest {
    @Test
    void startsInCreated() {
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("code-922", "title-904");
        assertEquals(StrictAmortizationRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("code-922", "title-904");
        try {
            item.moveTo(StrictAmortizationRecordStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAmortizationRecordStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("code-922", "title-904");
        item.setStatus(StrictAmortizationRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAmortizationRecordStatus.CREATED), "move");
    }
}
