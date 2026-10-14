package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseExceptionEngine engine = LeaseExceptionEngines.defaultLeaseExceptionEngine(Flags.newRegistry());
        LeaseException item = LeaseExceptions.newLeaseException("code-324", "title-114");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
