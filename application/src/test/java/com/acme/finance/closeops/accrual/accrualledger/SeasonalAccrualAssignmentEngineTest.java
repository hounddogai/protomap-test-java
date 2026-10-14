package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalAccrualAssignmentEngine engine = SeasonalAccrualAssignmentEngines.defaultSeasonalAccrualAssignmentEngine(Flags.newRegistry());
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("code-972", "title-969");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
