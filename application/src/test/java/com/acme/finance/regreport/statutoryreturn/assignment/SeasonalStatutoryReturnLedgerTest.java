package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnLedgerTest {
    @Test
    void startsInPlanned() {
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("code-360", "label-34");
        assertEquals(SeasonalStatutoryReturnLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("code-360", "label-34");
        try {
            item.moveTo(SeasonalStatutoryReturnLedgerStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalStatutoryReturnLedgerStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("code-360", "label-34");
        item.setStatus(SeasonalStatutoryReturnLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalStatutoryReturnLedgerStatus.PLANNED), "move");
    }
}
