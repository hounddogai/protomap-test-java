package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavRecordTest {
    @Test
    void startsInCreated() {
        NavRecord item = NavRecords.newNavRecord("code-309", "label-559");
        assertEquals(NavRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        NavRecord item = NavRecords.newNavRecord("code-309", "label-559");
        try {
            item.moveTo(NavRecordStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavRecordStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        NavRecord item = NavRecords.newNavRecord("code-309", "label-559");
        item.setStatus(NavRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavRecordStatus.CREATED), "move");
    }
}
