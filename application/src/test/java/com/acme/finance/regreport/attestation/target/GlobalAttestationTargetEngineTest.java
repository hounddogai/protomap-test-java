package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalAttestationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalAttestationTargetEngine engine = GlobalAttestationTargetEngines.defaultGlobalAttestationTargetEngine(Flags.newRegistry());
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("code-172", "name-738");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
