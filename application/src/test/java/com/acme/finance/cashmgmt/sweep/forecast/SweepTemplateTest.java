package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepTemplateTest {
    @Test
    void startsInIdle() {
        SweepTemplate item = SweepTemplates.newSweepTemplate("code-345", "title-545");
        assertEquals(SweepTemplateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        SweepTemplate item = SweepTemplates.newSweepTemplate("code-345", "title-545");
        try {
            item.moveTo(SweepTemplateStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepTemplateStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SweepTemplate item = SweepTemplates.newSweepTemplate("code-345", "title-545");
        item.setStatus(SweepTemplateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepTemplateStatus.IDLE), "move");
    }
}
