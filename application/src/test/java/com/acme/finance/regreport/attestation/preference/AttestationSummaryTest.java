package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationSummaryTest {
    @Test
    void startsInCreated() {
        AttestationSummary item = AttestationSummaries.newAttestationSummary("code-213", "name-455");
        assertEquals(AttestationSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        AttestationSummary item = AttestationSummaries.newAttestationSummary("code-213", "name-455");
        try {
            item.moveTo(AttestationSummaryStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationSummaryStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AttestationSummary item = AttestationSummaries.newAttestationSummary("code-213", "name-455");
        item.setStatus(AttestationSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationSummaryStatus.CREATED), "move");
    }
}
