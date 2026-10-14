package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedSweepTemplateTest {
    @Test
    void startsInRequested() {
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("code-230", "title-747");
        assertEquals(CappedSweepTemplateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("code-230", "title-747");
        try {
            item.moveTo(CappedSweepTemplateStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedSweepTemplateStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("code-230", "title-747");
        item.setStatus(CappedSweepTemplateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedSweepTemplateStatus.REQUESTED), "move");
    }
}
