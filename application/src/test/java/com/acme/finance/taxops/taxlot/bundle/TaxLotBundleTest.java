package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotBundleTest {
    @Test
    void startsInProposed() {
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("code-546", "title-12");
        assertEquals(TaxLotBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("code-546", "title-12");
        try {
            item.moveTo(TaxLotBundleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotBundleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TaxLotBundle item = TaxLotBundles.newTaxLotBundle("code-546", "title-12");
        item.setStatus(TaxLotBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotBundleStatus.PROPOSED), "move");
    }
}
