package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationPolicyTest {
    @Test
    void startsInPlanned() {
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("code-489", "label-525");
        assertEquals(AdaptiveAttestationPolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("code-489", "label-525");
        try {
            item.moveTo(AdaptiveAttestationPolicyStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveAttestationPolicyStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("code-489", "label-525");
        item.setStatus(AdaptiveAttestationPolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveAttestationPolicyStatus.PLANNED), "move");
    }
}
