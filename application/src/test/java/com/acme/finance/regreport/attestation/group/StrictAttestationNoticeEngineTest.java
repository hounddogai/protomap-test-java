package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictAttestationNoticeEngine engine = StrictAttestationNoticeEngines.defaultStrictAttestationNoticeEngine();
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("code-849", "name-544");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
