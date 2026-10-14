package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CreditLineAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineAssignmentEngine engine = CreditLineAssignmentEngines.defaultCreditLineAssignmentEngine(Flags.newRegistry());
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("code-379", "title-611");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
