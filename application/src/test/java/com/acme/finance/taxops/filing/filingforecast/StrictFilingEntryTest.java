package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingEntryTest {
    @Test
    void startsInCreated() {
        StrictFilingEntry item = StrictFilingEntries.newStrictFilingEntry("code-301", "title-577");
        assertEquals(StrictFilingEntryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictFilingEntry item = StrictFilingEntries.newStrictFilingEntry("code-301", "title-577");
        try {
            item.moveTo(StrictFilingEntryStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictFilingEntryStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictFilingEntry item = StrictFilingEntries.newStrictFilingEntry("code-301", "title-577");
        item.setStatus(StrictFilingEntryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictFilingEntryStatus.CREATED), "move");
    }
}
