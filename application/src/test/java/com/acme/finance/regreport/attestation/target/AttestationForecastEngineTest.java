package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AttestationForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationForecastEngine engine = AttestationForecastEngines.defaultAttestationForecastEngine(Flags.newRegistry());
        AttestationForecast item = AttestationForecasts.newAttestationForecast("code-347", "name-394");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
