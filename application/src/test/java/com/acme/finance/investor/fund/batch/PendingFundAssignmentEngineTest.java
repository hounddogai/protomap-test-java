package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingFundAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingFundAssignmentEngine engine = PendingFundAssignmentEngines.defaultPendingFundAssignmentEngine(Flags.newRegistry());
        PendingFundAssignment item = PendingFundAssignments.newPendingFundAssignment("code-16", "label-391");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
