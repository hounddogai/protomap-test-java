package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPaymentScheduleScoreEngine engine = GlobalPaymentScheduleScoreEngines.defaultGlobalPaymentScheduleScoreEngine(Flags.newRegistry());
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("code-245", "label-415");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
