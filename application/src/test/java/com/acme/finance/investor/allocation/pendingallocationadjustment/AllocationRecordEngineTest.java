package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationRecordEngine engine = AllocationRecordEngines.defaultAllocationRecordEngine(Flags.newRegistry());
        AllocationRecord item = AllocationRecords.newAllocationRecord("code-160", "label-287");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
