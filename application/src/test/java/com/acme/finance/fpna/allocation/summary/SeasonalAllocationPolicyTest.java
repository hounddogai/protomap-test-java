package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyTest {
    @Test
    void startsInOpen() {
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("code-942", "name-555");
        assertEquals(SeasonalAllocationPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("code-942", "name-555");
        try {
            item.moveTo(SeasonalAllocationPolicyStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalAllocationPolicyStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("code-942", "name-555");
        item.setStatus(SeasonalAllocationPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalAllocationPolicyStatus.OPEN), "move");
    }
}
