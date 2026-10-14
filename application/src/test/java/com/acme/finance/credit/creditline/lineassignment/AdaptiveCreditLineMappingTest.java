package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCreditLineMappingTest {
    @Test
    void startsInIdle() {
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("code-652", "name-237");
        assertEquals(AdaptiveCreditLineMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("code-652", "name-237");
        try {
            item.moveTo(AdaptiveCreditLineMappingStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCreditLineMappingStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("code-652", "name-237");
        item.setStatus(AdaptiveCreditLineMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCreditLineMappingStatus.IDLE), "move");
    }
}
