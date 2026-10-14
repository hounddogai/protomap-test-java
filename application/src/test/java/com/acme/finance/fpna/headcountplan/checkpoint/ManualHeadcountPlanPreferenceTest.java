package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualHeadcountPlanPreferenceTest {
    @Test
    void startsInIdle() {
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("code-604", "title-179");
        assertEquals(ManualHeadcountPlanPreferenceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("code-604", "title-179");
        try {
            item.moveTo(ManualHeadcountPlanPreferenceStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualHeadcountPlanPreferenceStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("code-604", "title-179");
        item.setStatus(ManualHeadcountPlanPreferenceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualHeadcountPlanPreferenceStatus.IDLE), "move");
    }
}
