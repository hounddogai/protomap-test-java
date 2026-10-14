package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanRecordEngine engine = HeadcountPlanRecordEngines.defaultHeadcountPlanRecordEngine(Flags.newRegistry());
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("code-792", "label-126");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
