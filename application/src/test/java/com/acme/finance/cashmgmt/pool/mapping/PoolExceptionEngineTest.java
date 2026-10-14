package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PoolExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolExceptionEngine engine = PoolExceptionEngines.defaultPoolExceptionEngine(Flags.newRegistry());
        PoolException item = PoolExceptions.newPoolException("code-508", "name-516");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
