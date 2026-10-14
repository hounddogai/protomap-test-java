package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictAttestationQuotaEngine engine = StrictAttestationQuotaEngines.defaultStrictAttestationQuotaEngine();
        StrictAttestationQuota item = StrictAttestationQuotas.newStrictAttestationQuota("code-151", "title-453");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
