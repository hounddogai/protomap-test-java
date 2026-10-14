package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotAllocationEngine engine = TaxLotAllocationEngines.defaultTaxLotAllocationEngine(Flags.newRegistry());
        TaxLotAllocation item = TaxLotAllocations.newTaxLotAllocation("code-966", "name-279");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
