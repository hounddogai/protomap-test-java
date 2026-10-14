package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalContractSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalContractSegmentEngine engine = SeasonalContractSegmentEngines.defaultSeasonalContractSegmentEngine(Flags.newRegistry());
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("code-633", "label-596");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
