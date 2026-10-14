package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceGroupTest {
    @Test
    void startsInRequested() {
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("code-803", "title-939");
        assertEquals(RollingStandalonePriceGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("code-803", "title-939");
        try {
            item.moveTo(RollingStandalonePriceGroupStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingStandalonePriceGroupStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("code-803", "title-939");
        item.setStatus(RollingStandalonePriceGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingStandalonePriceGroupStatus.REQUESTED), "move");
    }
}
