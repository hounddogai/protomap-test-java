package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideTest {
    @Test
    void startsInCreated() {
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("code-309", "label-123");
        assertEquals(ManualPolicyBreachOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("code-309", "label-123");
        try {
            item.moveTo(ManualPolicyBreachOverrideStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPolicyBreachOverrideStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("code-309", "label-123");
        item.setStatus(ManualPolicyBreachOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPolicyBreachOverrideStatus.CREATED), "move");
    }
}
