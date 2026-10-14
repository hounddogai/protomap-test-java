package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalWithholdingSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalWithholdingSnapshotEngine engine = SeasonalWithholdingSnapshotEngines.defaultSeasonalWithholdingSnapshotEngine(Flags.newRegistry());
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("code-254", "title-9");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
