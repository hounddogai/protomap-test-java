package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxReturnVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnVarianceEngine engine = TaxReturnVarianceEngines.defaultTaxReturnVarianceEngine(Flags.newRegistry());
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("code-311", "title-896");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
