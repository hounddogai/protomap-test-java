package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnNoticeTest {
    @Test
    void startsInCreated() {
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("code-105", "name-384");
        assertEquals(TaxReturnNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("code-105", "name-384");
        try {
            item.moveTo(TaxReturnNoticeStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnNoticeStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("code-105", "name-384");
        item.setStatus(TaxReturnNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnNoticeStatus.CREATED), "move");
    }
}
