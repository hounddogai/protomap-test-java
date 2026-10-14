package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceClaimTest {
    @Test
    void startsInDraft() {
        VarianceClaim item = VarianceClaims.newVarianceClaim("code-629", "label-559");
        assertEquals(VarianceClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        VarianceClaim item = VarianceClaims.newVarianceClaim("code-629", "label-559");
        try {
            item.moveTo(VarianceClaimStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceClaimStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VarianceClaim item = VarianceClaims.newVarianceClaim("code-629", "label-559");
        item.setStatus(VarianceClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceClaimStatus.DRAFT), "move");
    }
}
