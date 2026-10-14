package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureProfileTest {
    @Test
    void startsInPlanned() {
        ExposureProfile item = ExposureProfiles.newExposureProfile("code-404", "name-328");
        assertEquals(ExposureProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ExposureProfile item = ExposureProfiles.newExposureProfile("code-404", "name-328");
        try {
            item.moveTo(ExposureProfileStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureProfileStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ExposureProfile item = ExposureProfiles.newExposureProfile("code-404", "name-328");
        item.setStatus(ExposureProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureProfileStatus.PLANNED), "move");
    }
}
