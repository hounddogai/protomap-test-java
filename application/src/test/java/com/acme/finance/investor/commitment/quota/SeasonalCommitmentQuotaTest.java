package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaTest {
    @Test
    void startsInPlanned() {
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("code-892", "label-594");
        assertEquals(SeasonalCommitmentQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("code-892", "label-594");
        try {
            item.moveTo(SeasonalCommitmentQuotaStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCommitmentQuotaStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("code-892", "label-594");
        item.setStatus(SeasonalCommitmentQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCommitmentQuotaStatus.PLANNED), "move");
    }
}
