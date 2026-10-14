package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRollupTest {
    @Test
    void startsInOpen() {
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("code-941", "name-341");
        assertEquals(CreditLineRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("code-941", "name-341");
        try {
            item.moveTo(CreditLineRollupStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineRollupStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("code-941", "name-341");
        item.setStatus(CreditLineRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineRollupStatus.OPEN), "move");
    }
}
