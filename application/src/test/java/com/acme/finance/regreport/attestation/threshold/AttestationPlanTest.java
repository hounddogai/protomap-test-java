package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationPlanTest {
    @Test
    void startsInNew() {
        AttestationPlan item = AttestationPlans.newAttestationPlan("code-702", "name-959");
        assertEquals(AttestationPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        AttestationPlan item = AttestationPlans.newAttestationPlan("code-702", "name-959");
        try {
            item.moveTo(AttestationPlanStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationPlanStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationPlan item = AttestationPlans.newAttestationPlan("code-702", "name-959");
        item.setStatus(AttestationPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationPlanStatus.NEW), "move");
    }
}
