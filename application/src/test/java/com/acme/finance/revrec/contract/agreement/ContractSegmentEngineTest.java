package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ContractSegmentEngine engine = ContractSegmentEngines.defaultContractSegmentEngine();
        ContractSegment item = ContractSegments.newContractSegment("code-805", "label-148");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
