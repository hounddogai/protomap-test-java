package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionQuotaEngine engine = DistributionQuotaEngines.defaultDistributionQuotaEngine(Flags.newRegistry());
        DistributionQuota item = DistributionQuotas.newDistributionQuota("code-985", "label-791");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
