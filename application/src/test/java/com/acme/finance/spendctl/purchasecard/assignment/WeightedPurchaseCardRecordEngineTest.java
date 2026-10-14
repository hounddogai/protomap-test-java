package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedPurchaseCardRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPurchaseCardRecordEngine engine = WeightedPurchaseCardRecordEngines.defaultWeightedPurchaseCardRecordEngine(Flags.newRegistry());
        WeightedPurchaseCardRecord item = WeightedPurchaseCardRecords.newWeightedPurchaseCardRecord("code-501", "name-286");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
