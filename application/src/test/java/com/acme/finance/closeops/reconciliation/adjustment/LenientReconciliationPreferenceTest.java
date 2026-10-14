package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReconciliationPreferenceTest {
    @Test
    void startsInCreated() {
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("code-324", "name-480");
        assertEquals(LenientReconciliationPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("code-324", "name-480");
        try {
            item.moveTo(LenientReconciliationPreferenceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientReconciliationPreferenceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("code-324", "name-480");
        item.setStatus(LenientReconciliationPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientReconciliationPreferenceStatus.CREATED), "move");
    }
}
