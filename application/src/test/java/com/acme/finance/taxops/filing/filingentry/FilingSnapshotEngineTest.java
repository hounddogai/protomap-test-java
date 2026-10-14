package com.acme.finance.taxops.filing.filingentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingSnapshotEngine engine = FilingSnapshotEngines.defaultFilingSnapshotEngine(Flags.newRegistry());
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("code-596", "label-61");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
