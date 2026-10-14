package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WithholdingRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingRollupEngine engine = WithholdingRollupEngines.defaultWithholdingRollupEngine(Flags.newRegistry());
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("code-277", "title-61");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
