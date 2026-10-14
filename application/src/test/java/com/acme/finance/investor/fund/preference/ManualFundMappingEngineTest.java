package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualFundMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualFundMappingEngine engine = ManualFundMappingEngines.defaultManualFundMappingEngine(Flags.newRegistry());
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("code-517", "label-298");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
