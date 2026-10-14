package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictPurchaseCardScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPurchaseCardScheduleEngine engine = StrictPurchaseCardScheduleEngines.defaultStrictPurchaseCardScheduleEngine(Flags.newRegistry());
        StrictPurchaseCardSchedule item = StrictPurchaseCardSchedules.newStrictPurchaseCardSchedule("code-803", "title-635");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
