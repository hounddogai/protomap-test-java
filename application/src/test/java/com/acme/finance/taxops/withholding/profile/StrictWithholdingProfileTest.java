package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictWithholdingProfileTest {
    @Test
    void startsInPlanned() {
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("code-256", "name-475");
        assertEquals(StrictWithholdingProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("code-256", "name-475");
        try {
            item.moveTo(StrictWithholdingProfileStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictWithholdingProfileStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("code-256", "name-475");
        item.setStatus(StrictWithholdingProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictWithholdingProfileStatus.PLANNED), "move");
    }
}
