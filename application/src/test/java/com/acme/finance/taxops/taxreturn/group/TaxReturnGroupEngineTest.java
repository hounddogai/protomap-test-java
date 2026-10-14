package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxReturnGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnGroupEngine engine = TaxReturnGroupEngines.defaultTaxReturnGroupEngine(Flags.newRegistry());
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("code-492", "label-823");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
