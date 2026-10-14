package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientContractSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientContractSegmentEngine engine = LenientContractSegmentEngines.defaultLenientContractSegmentEngine(Flags.newRegistry());
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("code-576", "title-653");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
