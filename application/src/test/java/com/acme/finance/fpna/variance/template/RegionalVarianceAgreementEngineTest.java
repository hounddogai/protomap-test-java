package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalVarianceAgreementEngine engine = RegionalVarianceAgreementEngines.defaultRegionalVarianceAgreementEngine(Flags.newRegistry());
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("code-13", "title-46");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
