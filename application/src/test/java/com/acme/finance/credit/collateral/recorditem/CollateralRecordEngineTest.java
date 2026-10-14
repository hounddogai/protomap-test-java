package com.acme.finance.credit.collateral.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralRecordEngine engine = CollateralRecordEngines.defaultCollateralRecordEngine(Flags.newRegistry());
        CollateralRecord item = CollateralRecords.newCollateralRecord("code-770", "label-104");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
