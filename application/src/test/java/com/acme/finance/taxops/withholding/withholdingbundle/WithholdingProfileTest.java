package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingProfileTest {
    @Test
    void startsInPlanned() {
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("code-30", "title-113");
        assertEquals(WithholdingProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("code-30", "title-113");
        try {
            item.moveTo(WithholdingProfileStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingProfileStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("code-30", "title-113");
        item.setStatus(WithholdingProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingProfileStatus.PLANNED), "move");
    }
}
