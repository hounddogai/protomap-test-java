package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultFundMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultFundMappingEngine engine = DefaultFundMappingEngines.defaultDefaultFundMappingEngine(Flags.newRegistry());
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("code-461", "name-161");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
