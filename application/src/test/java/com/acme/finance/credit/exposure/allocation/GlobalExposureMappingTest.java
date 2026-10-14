package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalExposureMappingTest {
    @Test
    void startsInIdle() {
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("code-179", "name-667");
        assertEquals(GlobalExposureMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("code-179", "name-667");
        try {
            item.moveTo(GlobalExposureMappingStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalExposureMappingStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("code-179", "name-667");
        item.setStatus(GlobalExposureMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalExposureMappingStatus.IDLE), "move");
    }
}
