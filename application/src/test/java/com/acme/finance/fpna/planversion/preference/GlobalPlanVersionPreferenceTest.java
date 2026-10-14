package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceTest {
    @Test
    void startsInCreated() {
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("code-779", "name-622");
        assertEquals(GlobalPlanVersionPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("code-779", "name-622");
        try {
            item.moveTo(GlobalPlanVersionPreferenceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPlanVersionPreferenceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("code-779", "name-622");
        item.setStatus(GlobalPlanVersionPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPlanVersionPreferenceStatus.CREATED), "move");
    }
}
