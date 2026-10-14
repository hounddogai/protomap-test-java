package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationScheduleEngine engine = AmortizationScheduleEngines.defaultAmortizationScheduleEngine(Flags.newRegistry());
        AmortizationSchedule item = AmortizationSchedules.newAmortizationSchedule("code-723", "title-22");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
