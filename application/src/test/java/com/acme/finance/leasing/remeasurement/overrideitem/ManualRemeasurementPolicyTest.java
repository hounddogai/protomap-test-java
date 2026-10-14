package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicyTest {
    @Test
    void startsInOpen() {
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("code-215", "label-666");
        assertEquals(ManualRemeasurementPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("code-215", "label-666");
        try {
            item.moveTo(ManualRemeasurementPolicyStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualRemeasurementPolicyStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("code-215", "label-666");
        item.setStatus(ManualRemeasurementPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualRemeasurementPolicyStatus.OPEN), "move");
    }
}
