package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultTaxReturnAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultTaxReturnAgreementEngine engine = DefaultTaxReturnAgreementEngines.defaultDefaultTaxReturnAgreementEngine(Flags.newRegistry());
        DefaultTaxReturnAgreement item = DefaultTaxReturnAgreements.newDefaultTaxReturnAgreement("code-456", "name-946");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
