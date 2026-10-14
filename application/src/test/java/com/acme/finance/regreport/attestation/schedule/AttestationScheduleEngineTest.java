package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationScheduleEngine engine = AttestationScheduleEngines.defaultAttestationScheduleEngine(Flags.newRegistry());
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("code-891", "label-429");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
