package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceGroupTest {
    @Test
    void startsInCreated() {
        VarianceGroup item = VarianceGroups.newVarianceGroup("code-539", "title-539");
        assertEquals(VarianceGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        VarianceGroup item = VarianceGroups.newVarianceGroup("code-539", "title-539");
        try {
            item.moveTo(VarianceGroupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceGroupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        VarianceGroup item = VarianceGroups.newVarianceGroup("code-539", "title-539");
        item.setStatus(VarianceGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceGroupStatus.CREATED), "move");
    }
}
