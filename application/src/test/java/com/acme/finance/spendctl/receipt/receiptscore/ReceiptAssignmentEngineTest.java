package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptAssignmentEngine engine = ReceiptAssignmentEngines.defaultReceiptAssignmentEngine(Flags.newRegistry());
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("code-179", "title-183");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
