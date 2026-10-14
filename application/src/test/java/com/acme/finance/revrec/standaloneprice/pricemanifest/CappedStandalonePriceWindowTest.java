package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceWindowTest {
    @Test
    void startsInProposed() {
        CappedStandalonePriceWindow item = CappedStandalonePriceWindows.newCappedStandalonePriceWindow("code-418", "label-725");
        assertEquals(CappedStandalonePriceWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedStandalonePriceWindow item = CappedStandalonePriceWindows.newCappedStandalonePriceWindow("code-418", "label-725");
        try {
            item.moveTo(CappedStandalonePriceWindowStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedStandalonePriceWindowStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedStandalonePriceWindow item = CappedStandalonePriceWindows.newCappedStandalonePriceWindow("code-418", "label-725");
        item.setStatus(CappedStandalonePriceWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedStandalonePriceWindowStatus.PROPOSED), "move");
    }
}
