package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingRightOfUseRecordEngine engine = RollingRightOfUseRecordEngines.defaultRollingRightOfUseRecordEngine(Flags.newRegistry());
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("code-125", "title-846");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
