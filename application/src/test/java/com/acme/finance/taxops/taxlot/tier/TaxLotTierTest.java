package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotTierTest {
    @Test
    void startsInRequested() {
        TaxLotTier item = TaxLotTiers.newTaxLotTier("code-473", "title-918");
        assertEquals(TaxLotTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TaxLotTier item = TaxLotTiers.newTaxLotTier("code-473", "title-918");
        try {
            item.moveTo(TaxLotTierStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotTierStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxLotTier item = TaxLotTiers.newTaxLotTier("code-473", "title-918");
        item.setStatus(TaxLotTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotTierStatus.REQUESTED), "move");
    }
}
