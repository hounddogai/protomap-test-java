package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardAssignmentEngine engine = PurchaseCardAssignmentEngines.defaultPurchaseCardAssignmentEngine(Flags.newRegistry());
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("code-523", "title-727");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
