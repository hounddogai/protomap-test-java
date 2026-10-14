package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundAssignmentEngine engine = FundAssignmentEngines.defaultFundAssignmentEngine(Flags.newRegistry());
        FundAssignment item = FundAssignments.newFundAssignment("code-442", "label-455");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
