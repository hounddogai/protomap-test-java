package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationMetricTest {
    @Test
    void startsInCreated() {
        AttestationMetric item = AttestationMetrics.newAttestationMetric("code-873", "label-79");
        assertEquals(AttestationMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AttestationMetric item = AttestationMetrics.newAttestationMetric("code-873", "label-79");
        try {
            item.moveTo(AttestationMetricStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationMetricStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AttestationMetric item = AttestationMetrics.newAttestationMetric("code-873", "label-79");
        item.setStatus(AttestationMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationMetricStatus.CREATED), "move");
    }
}
