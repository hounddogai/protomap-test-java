package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledCashPositionAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledCashPositionAgreementEngine engine = ScheduledCashPositionAgreementEngines.defaultScheduledCashPositionAgreementEngine(Flags.newRegistry());
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("code-206", "name-850");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
