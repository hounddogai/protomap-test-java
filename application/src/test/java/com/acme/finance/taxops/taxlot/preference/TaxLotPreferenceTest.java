package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotPreferenceTest {
    @Test
    void startsInIdle() {
        TaxLotPreference item = TaxLotPreferences.newTaxLotPreference("code-40", "title-959");
        assertEquals(TaxLotPreferenceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        TaxLotPreference item = TaxLotPreferences.newTaxLotPreference("code-40", "title-959");
        try {
            item.moveTo(TaxLotPreferenceStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotPreferenceStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxLotPreference item = TaxLotPreferences.newTaxLotPreference("code-40", "title-959");
        item.setStatus(TaxLotPreferenceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotPreferenceStatus.IDLE), "move");
    }
}
