package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledTaxLotCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledTaxLotCheckpointEngine engine = ScheduledTaxLotCheckpointEngines.defaultScheduledTaxLotCheckpointEngine(Flags.newRegistry());
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("code-368", "title-198");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
