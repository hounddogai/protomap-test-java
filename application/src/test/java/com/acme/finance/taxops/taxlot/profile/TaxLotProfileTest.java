package com.acme.finance.taxops.taxlot.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotProfileTest {
    @Test
    void startsInRequested() {
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("code-824", "title-779");
        assertEquals(TaxLotProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("code-824", "title-779");
        try {
            item.moveTo(TaxLotProfileStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotProfileStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("code-824", "title-779");
        item.setStatus(TaxLotProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotProfileStatus.REQUESTED), "move");
    }
}
