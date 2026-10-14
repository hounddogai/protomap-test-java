package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineWindowTest {
    @Test
    void startsInOpen() {
        CreditLineWindow item = CreditLineWindows.newCreditLineWindow("code-351", "name-986");
        assertEquals(CreditLineWindowStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        CreditLineWindow item = CreditLineWindows.newCreditLineWindow("code-351", "name-986");
        try {
            item.moveTo(CreditLineWindowStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineWindowStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CreditLineWindow item = CreditLineWindows.newCreditLineWindow("code-351", "name-986");
        item.setStatus(CreditLineWindowStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineWindowStatus.OPEN), "move");
    }
}
