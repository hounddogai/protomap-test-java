package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationDigestTest {
    @Test
    void startsInProposed() {
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("code-30", "title-188");
        assertEquals(ManualAmortizationDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("code-30", "title-188");
        try {
            item.moveTo(ManualAmortizationDigestStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAmortizationDigestStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("code-30", "title-188");
        item.setStatus(ManualAmortizationDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAmortizationDigestStatus.PROPOSED), "move");
    }
}
