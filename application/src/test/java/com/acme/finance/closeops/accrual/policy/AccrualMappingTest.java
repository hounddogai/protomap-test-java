package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualMappingTest {
    @Test
    void startsInRequested() {
        AccrualMapping item = AccrualMappings.newAccrualMapping("code-132", "label-445");
        assertEquals(AccrualMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AccrualMapping item = AccrualMappings.newAccrualMapping("code-132", "label-445");
        try {
            item.moveTo(AccrualMappingStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualMappingStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AccrualMapping item = AccrualMappings.newAccrualMapping("code-132", "label-445");
        item.setStatus(AccrualMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualMappingStatus.REQUESTED), "move");
    }
}
