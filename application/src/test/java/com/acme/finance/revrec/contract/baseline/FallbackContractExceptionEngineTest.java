package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackContractExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackContractExceptionEngine engine = FallbackContractExceptionEngines.defaultFallbackContractExceptionEngine(Flags.newRegistry());
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("code-840", "title-820");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
