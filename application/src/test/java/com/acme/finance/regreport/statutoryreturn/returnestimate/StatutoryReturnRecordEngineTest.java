package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnRecordEngine engine = StatutoryReturnRecordEngines.defaultStatutoryReturnRecordEngine(Flags.newRegistry());
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("code-175", "name-562");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
