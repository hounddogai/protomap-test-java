package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBaselineTest {
    @Test
    void startsInDraft() {
        CreditLineBaseline item = CreditLineBaselines.newCreditLineBaseline("code-948", "name-747");
        assertEquals(CreditLineBaselineStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        CreditLineBaseline item = CreditLineBaselines.newCreditLineBaseline("code-948", "name-747");
        try {
            item.moveTo(CreditLineBaselineStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineBaselineStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CreditLineBaseline item = CreditLineBaselines.newCreditLineBaseline("code-948", "name-747");
        item.setStatus(CreditLineBaselineStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineBaselineStatus.DRAFT), "move");
    }
}
