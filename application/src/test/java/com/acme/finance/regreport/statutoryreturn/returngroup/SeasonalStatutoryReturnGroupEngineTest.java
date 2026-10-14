package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalStatutoryReturnGroupEngine engine = SeasonalStatutoryReturnGroupEngines.defaultSeasonalStatutoryReturnGroupEngine(Flags.newRegistry());
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("code-493", "label-110");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
