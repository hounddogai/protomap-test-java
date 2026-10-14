package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionMappingEngine engine = CashPositionMappingEngines.defaultCashPositionMappingEngine(Flags.newRegistry());
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("code-821", "title-486");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
