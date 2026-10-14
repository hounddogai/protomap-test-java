package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalThresholdTest {
    @Test
    void startsInOpen() {
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("code-840", "title-381");
        assertEquals(RenewalThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("code-840", "title-381");
        try {
            item.moveTo(RenewalThresholdStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalThresholdStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("code-840", "title-381");
        item.setStatus(RenewalThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalThresholdStatus.OPEN), "move");
    }
}
