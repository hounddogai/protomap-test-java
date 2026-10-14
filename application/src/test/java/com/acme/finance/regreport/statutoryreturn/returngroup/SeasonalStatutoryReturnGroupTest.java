package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupTest {
    @Test
    void startsInNew() {
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("code-493", "label-110");
        assertEquals(SeasonalStatutoryReturnGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("code-493", "label-110");
        try {
            item.moveTo(SeasonalStatutoryReturnGroupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalStatutoryReturnGroupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("code-493", "label-110");
        item.setStatus(SeasonalStatutoryReturnGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalStatutoryReturnGroupStatus.NEW), "move");
    }
}
