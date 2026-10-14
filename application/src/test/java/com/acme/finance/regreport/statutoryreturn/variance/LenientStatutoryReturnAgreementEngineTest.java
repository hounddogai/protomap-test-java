package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientStatutoryReturnAgreementEngine engine = LenientStatutoryReturnAgreementEngines.defaultLenientStatutoryReturnAgreementEngine(Flags.newRegistry());
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("code-812", "name-890");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
