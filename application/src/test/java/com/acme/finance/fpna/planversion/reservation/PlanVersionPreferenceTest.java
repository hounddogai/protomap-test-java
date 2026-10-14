package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPreferenceTest {
    @Test
    void startsInCreated() {
        PlanVersionPreference item = PlanVersionPreferences.newPlanVersionPreference("code-490", "name-993");
        assertEquals(PlanVersionPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PlanVersionPreference item = PlanVersionPreferences.newPlanVersionPreference("code-490", "name-993");
        try {
            item.moveTo(PlanVersionPreferenceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionPreferenceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PlanVersionPreference item = PlanVersionPreferences.newPlanVersionPreference("code-490", "name-993");
        item.setStatus(PlanVersionPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionPreferenceStatus.CREATED), "move");
    }
}
