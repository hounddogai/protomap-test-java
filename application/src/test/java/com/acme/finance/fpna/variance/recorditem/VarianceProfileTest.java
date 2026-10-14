package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceProfileTest {
    @Test
    void startsInOpen() {
        VarianceProfile item = VarianceProfiles.newVarianceProfile("code-38", "name-967");
        assertEquals(VarianceProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        VarianceProfile item = VarianceProfiles.newVarianceProfile("code-38", "name-967");
        try {
            item.moveTo(VarianceProfileStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceProfileStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        VarianceProfile item = VarianceProfiles.newVarianceProfile("code-38", "name-967");
        item.setStatus(VarianceProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceProfileStatus.OPEN), "move");
    }
}
