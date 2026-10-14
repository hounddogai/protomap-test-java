package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureTargetTest {
    @Test
    void startsInProposed() {
        ExposureTarget item = ExposureTargets.newExposureTarget("code-927", "label-204");
        assertEquals(ExposureTargetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ExposureTarget item = ExposureTargets.newExposureTarget("code-927", "label-204");
        try {
            item.moveTo(ExposureTargetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureTargetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ExposureTarget item = ExposureTargets.newExposureTarget("code-927", "label-204");
        item.setStatus(ExposureTargetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureTargetStatus.PROPOSED), "move");
    }
}
