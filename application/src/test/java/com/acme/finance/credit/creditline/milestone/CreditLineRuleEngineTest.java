package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CreditLineRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineRuleEngine engine = CreditLineRuleEngines.defaultCreditLineRuleEngine(Flags.newRegistry());
        CreditLineRule item = CreditLineRules.newCreditLineRule("code-43", "name-399");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
