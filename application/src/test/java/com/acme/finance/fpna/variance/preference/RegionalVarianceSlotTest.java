package com.acme.finance.fpna.variance.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVarianceSlotTest {
    @Test
    void startsInProposed() {
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("code-107", "name-751");
        assertEquals(RegionalVarianceSlotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("code-107", "name-751");
        try {
            item.moveTo(RegionalVarianceSlotStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalVarianceSlotStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("code-107", "name-751");
        item.setStatus(RegionalVarianceSlotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalVarianceSlotStatus.PROPOSED), "move");
    }
}
