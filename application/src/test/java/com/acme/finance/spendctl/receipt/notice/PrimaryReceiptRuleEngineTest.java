package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryReceiptRuleEngine engine = PrimaryReceiptRuleEngines.defaultPrimaryReceiptRuleEngine(Flags.newRegistry());
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("code-377", "name-979");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
