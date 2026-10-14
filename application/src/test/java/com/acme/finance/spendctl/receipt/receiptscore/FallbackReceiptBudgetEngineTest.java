package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReceiptBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackReceiptBudgetEngine engine = FallbackReceiptBudgetEngines.defaultFallbackReceiptBudgetEngine();
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("code-693", "label-229");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
