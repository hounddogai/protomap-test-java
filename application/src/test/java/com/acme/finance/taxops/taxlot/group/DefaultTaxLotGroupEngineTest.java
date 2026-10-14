package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultTaxLotGroupEngine engine = DefaultTaxLotGroupEngines.defaultDefaultTaxLotGroupEngine(Flags.newRegistry());
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("code-581", "label-204");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
