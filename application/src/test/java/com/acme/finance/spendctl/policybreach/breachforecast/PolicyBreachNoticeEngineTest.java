package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachNoticeEngine engine = PolicyBreachNoticeEngines.defaultPolicyBreachNoticeEngine(Flags.newRegistry());
        PolicyBreachNotice item = PolicyBreachNotices.newPolicyBreachNotice("code-391", "title-620");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
