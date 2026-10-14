package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachDraftTest {
    @Test
    void startsInPlanned() {
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("code-179", "name-987");
        assertEquals(WeightedPolicyBreachDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("code-179", "name-987");
        try {
            item.moveTo(WeightedPolicyBreachDraftStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPolicyBreachDraftStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("code-179", "name-987");
        item.setStatus(WeightedPolicyBreachDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPolicyBreachDraftStatus.PLANNED), "move");
    }
}
