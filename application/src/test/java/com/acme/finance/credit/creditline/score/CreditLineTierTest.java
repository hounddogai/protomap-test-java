package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineTierTest {
    @Test
    void startsInNew() {
        CreditLineTier item = CreditLineTiers.newCreditLineTier("code-641", "label-738");
        assertEquals(CreditLineTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CreditLineTier item = CreditLineTiers.newCreditLineTier("code-641", "label-738");
        try {
            item.moveTo(CreditLineTierStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineTierStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CreditLineTier item = CreditLineTiers.newCreditLineTier("code-641", "label-738");
        item.setStatus(CreditLineTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineTierStatus.NEW), "move");
    }
}
