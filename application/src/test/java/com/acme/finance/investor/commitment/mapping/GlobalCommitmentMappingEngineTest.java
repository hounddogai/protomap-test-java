package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCommitmentMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalCommitmentMappingEngine engine = GlobalCommitmentMappingEngines.defaultGlobalCommitmentMappingEngine();
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("code-266", "title-580");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
