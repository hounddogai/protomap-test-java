package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanAgreementEngine engine = HeadcountPlanAgreementEngines.defaultHeadcountPlanAgreementEngine(Flags.newRegistry());
        HeadcountPlanAgreement item = HeadcountPlanAgreements.newHeadcountPlanAgreement("code-269", "name-424");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
