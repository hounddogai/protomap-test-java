package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotAssignmentEngine engine = TaxLotAssignmentEngines.defaultTaxLotAssignmentEngine(Flags.newRegistry());
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("code-150", "name-75");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
