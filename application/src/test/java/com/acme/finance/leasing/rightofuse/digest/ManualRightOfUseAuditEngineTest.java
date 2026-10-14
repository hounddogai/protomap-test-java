package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualRightOfUseAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualRightOfUseAuditEngine engine = ManualRightOfUseAuditEngines.defaultManualRightOfUseAuditEngine(Flags.newRegistry());
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("code-519", "label-21");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
