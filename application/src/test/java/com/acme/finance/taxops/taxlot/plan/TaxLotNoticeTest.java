package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotNoticeTest {
    @Test
    void startsInProposed() {
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("code-776", "name-635");
        assertEquals(TaxLotNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("code-776", "name-635");
        try {
            item.moveTo(TaxLotNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("code-776", "name-635");
        item.setStatus(TaxLotNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotNoticeStatus.PROPOSED), "move");
    }
}
