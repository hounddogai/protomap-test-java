package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSubmissionThresholdTest {
    @Test
    void startsInCreated() {
        RegionalSubmissionThreshold item = RegionalSubmissionThresholds.newRegionalSubmissionThreshold("code-585", "title-384");
        assertEquals(RegionalSubmissionThresholdStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RegionalSubmissionThreshold item = RegionalSubmissionThresholds.newRegionalSubmissionThreshold("code-585", "title-384");
        try {
            item.moveTo(RegionalSubmissionThresholdStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalSubmissionThresholdStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalSubmissionThreshold item = RegionalSubmissionThresholds.newRegionalSubmissionThreshold("code-585", "title-384");
        item.setStatus(RegionalSubmissionThresholdStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalSubmissionThresholdStatus.CREATED), "move");
    }
}
