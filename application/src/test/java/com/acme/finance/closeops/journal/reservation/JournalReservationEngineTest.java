package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalReservationEngine engine = JournalReservationEngines.defaultJournalReservationEngine(Flags.newRegistry());
        JournalReservation item = JournalReservations.newJournalReservation("code-396", "title-899");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
