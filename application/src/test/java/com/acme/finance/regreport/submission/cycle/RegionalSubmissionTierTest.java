package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSubmissionTierTest {
    @Test
    void startsInProposed() {
        RegionalSubmissionTier item = RegionalSubmissionTiers.newRegionalSubmissionTier("code-886", "title-808");
        assertEquals(RegionalSubmissionTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RegionalSubmissionTier item = RegionalSubmissionTiers.newRegionalSubmissionTier("code-886", "title-808");
        try {
            item.moveTo(RegionalSubmissionTierStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalSubmissionTierStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RegionalSubmissionTier item = RegionalSubmissionTiers.newRegionalSubmissionTier("code-886", "title-808");
        item.setStatus(RegionalSubmissionTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalSubmissionTierStatus.PROPOSED), "move");
    }
}
