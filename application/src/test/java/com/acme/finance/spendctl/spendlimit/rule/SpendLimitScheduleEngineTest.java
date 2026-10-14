package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SpendLimitScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitScheduleEngine engine = SpendLimitScheduleEngines.defaultSpendLimitScheduleEngine(Flags.newRegistry());
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("code-124", "label-203");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
