package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxReturnDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnDigestEngine engine = TaxReturnDigestEngines.defaultTaxReturnDigestEngine(Flags.newRegistry());
        TaxReturnDigest item = TaxReturnDigests.newTaxReturnDigest("code-338", "name-13");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
