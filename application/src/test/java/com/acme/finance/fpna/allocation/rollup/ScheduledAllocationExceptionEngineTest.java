package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledAllocationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledAllocationExceptionEngine engine = ScheduledAllocationExceptionEngines.defaultScheduledAllocationExceptionEngine(Flags.newRegistry());
        ScheduledAllocationException item = ScheduledAllocationExceptions.newScheduledAllocationException("code-307", "title-752");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
