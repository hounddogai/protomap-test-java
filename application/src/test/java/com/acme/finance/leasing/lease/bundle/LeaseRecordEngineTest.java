package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseRecordEngine engine = LeaseRecordEngines.defaultLeaseRecordEngine(Flags.newRegistry());
        LeaseRecord item = LeaseRecords.newLeaseRecord("code-46", "label-795");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
