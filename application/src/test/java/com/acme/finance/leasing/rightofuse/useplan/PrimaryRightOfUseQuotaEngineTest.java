package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryRightOfUseQuotaEngine engine = PrimaryRightOfUseQuotaEngines.defaultPrimaryRightOfUseQuotaEngine(Flags.newRegistry());
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("code-553", "label-917");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
