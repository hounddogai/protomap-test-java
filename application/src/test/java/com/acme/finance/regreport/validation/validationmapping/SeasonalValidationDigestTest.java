package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalValidationDigestTest {
    @Test
    void startsInIdle() {
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("code-823", "name-644");
        assertEquals(SeasonalValidationDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("code-823", "name-644");
        try {
            item.moveTo(SeasonalValidationDigestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalValidationDigestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("code-823", "name-644");
        item.setStatus(SeasonalValidationDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalValidationDigestStatus.IDLE), "move");
    }
}
