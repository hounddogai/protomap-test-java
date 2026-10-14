package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionAgreementEngine engine = PlanVersionAgreementEngines.defaultPlanVersionAgreementEngine(Flags.newRegistry());
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("code-552", "title-986");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
