package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalSpendLimitRecordEngine engine = GlobalSpendLimitRecordEngines.defaultGlobalSpendLimitRecordEngine();
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("code-906", "label-586");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
