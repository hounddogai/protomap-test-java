package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotGroupTest {
    @Test
    void startsInRequested() {
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("code-819", "title-97");
        assertEquals(TaxLotGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("code-819", "title-97");
        try {
            item.moveTo(TaxLotGroupStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotGroupStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("code-819", "title-97");
        item.setStatus(TaxLotGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotGroupStatus.REQUESTED), "move");
    }
}
