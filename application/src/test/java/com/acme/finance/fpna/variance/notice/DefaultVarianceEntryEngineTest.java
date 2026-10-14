package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultVarianceEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultVarianceEntryEngine engine = DefaultVarianceEntryEngines.defaultDefaultVarianceEntryEngine(Flags.newRegistry());
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("code-814", "title-780");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
