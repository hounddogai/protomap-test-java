package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryCommitmentScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryCommitmentScheduleEngine engine = PrimaryCommitmentScheduleEngines.defaultPrimaryCommitmentScheduleEngine(Flags.newRegistry());
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("code-152", "label-978");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
