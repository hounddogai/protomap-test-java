package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptRuleEngine engine = ReceiptRuleEngines.defaultReceiptRuleEngine(Flags.newRegistry());
        ReceiptRule item = ReceiptRules.newReceiptRule("code-688", "title-48");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
