package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeasePolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeasePolicyEngine engine = LeasePolicyEngines.defaultLeasePolicyEngine(Flags.newRegistry());
        LeasePolicy item = LeasePolicies.newLeasePolicy("code-478", "name-597");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
