package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualExposurePolicyTest {
    @Test
    void startsInPlanned() {
        ManualExposurePolicy item = ManualExposurePolicies.newManualExposurePolicy("code-722", "name-220");
        assertEquals(ManualExposurePolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ManualExposurePolicy item = ManualExposurePolicies.newManualExposurePolicy("code-722", "name-220");
        try {
            item.moveTo(ManualExposurePolicyStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualExposurePolicyStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualExposurePolicy item = ManualExposurePolicies.newManualExposurePolicy("code-722", "name-220");
        item.setStatus(ManualExposurePolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualExposurePolicyStatus.PLANNED), "move");
    }
}
