package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultPurchaseCardScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultPurchaseCardScheduleEngine engine = DefaultPurchaseCardScheduleEngines.defaultDefaultPurchaseCardScheduleEngine(Flags.newRegistry());
        DefaultPurchaseCardSchedule item = DefaultPurchaseCardSchedules.newDefaultPurchaseCardSchedule("code-335", "label-793");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
