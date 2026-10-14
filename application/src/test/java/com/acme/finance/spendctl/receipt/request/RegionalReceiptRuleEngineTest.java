package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalReceiptRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalReceiptRuleEngine engine = RegionalReceiptRuleEngines.defaultRegionalReceiptRuleEngine(Flags.newRegistry());
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("code-263", "title-535");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
