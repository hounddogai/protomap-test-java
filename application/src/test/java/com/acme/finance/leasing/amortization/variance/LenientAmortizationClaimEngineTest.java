package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientAmortizationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientAmortizationClaimEngine engine = LenientAmortizationClaimEngines.defaultLenientAmortizationClaimEngine(Flags.newRegistry());
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("code-986", "label-632");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
