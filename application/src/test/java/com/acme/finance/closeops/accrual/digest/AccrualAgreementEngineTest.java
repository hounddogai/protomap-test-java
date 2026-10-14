package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualAgreementEngine engine = AccrualAgreementEngines.defaultAccrualAgreementEngine(Flags.newRegistry());
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("code-340", "name-119");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
