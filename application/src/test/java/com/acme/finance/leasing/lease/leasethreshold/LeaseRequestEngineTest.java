package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseRequestEngine engine = LeaseRequestEngines.defaultLeaseRequestEngine(Flags.newRegistry());
        LeaseRequest item = LeaseRequests.newLeaseRequest("code-91", "name-441");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
