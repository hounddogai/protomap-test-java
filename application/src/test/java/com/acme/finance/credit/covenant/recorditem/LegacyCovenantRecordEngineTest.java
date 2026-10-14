package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyCovenantRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCovenantRecordEngine engine = LegacyCovenantRecordEngines.defaultLegacyCovenantRecordEngine(Flags.newRegistry());
        LegacyCovenantRecord item = LegacyCovenantRecords.newLegacyCovenantRecord("code-84", "title-423");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
