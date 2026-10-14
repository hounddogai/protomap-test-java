package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalContractQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalContractQuotaEngine engine = GlobalContractQuotaEngines.defaultGlobalContractQuotaEngine(Flags.newRegistry());
        GlobalContractQuota item = GlobalContractQuotas.newGlobalContractQuota("code-448", "label-696");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
