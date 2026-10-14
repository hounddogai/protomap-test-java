package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxLotTierTest {
    @Test
    void startsInProposed() {
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("code-678", "title-588");
        assertEquals(TieredTaxLotTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("code-678", "title-588");
        try {
            item.moveTo(TieredTaxLotTierStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredTaxLotTierStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredTaxLotTier item = TieredTaxLotTiers.newTieredTaxLotTier("code-678", "title-588");
        item.setStatus(TieredTaxLotTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredTaxLotTierStatus.PROPOSED), "move");
    }
}
