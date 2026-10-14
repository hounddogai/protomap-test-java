package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentReservationEngine engine = CommitmentReservationEngines.defaultCommitmentReservationEngine(Flags.newRegistry());
        CommitmentReservation item = CommitmentReservations.newCommitmentReservation("code-339", "title-259");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
