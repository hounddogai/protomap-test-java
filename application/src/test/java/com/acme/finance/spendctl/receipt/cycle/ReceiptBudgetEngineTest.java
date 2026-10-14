package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptBudgetEngine engine = ReceiptBudgetEngines.defaultReceiptBudgetEngine(Flags.newRegistry());
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("code-600", "label-4");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
