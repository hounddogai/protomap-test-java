package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingSubmissionReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingSubmissionReservationEngine engine = RollingSubmissionReservationEngines.defaultRollingSubmissionReservationEngine(Flags.newRegistry());
        RollingSubmissionReservation item = RollingSubmissionReservations.newRollingSubmissionReservation("code-506", "label-504");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
