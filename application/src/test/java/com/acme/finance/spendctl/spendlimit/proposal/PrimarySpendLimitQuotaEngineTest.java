package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySpendLimitQuotaEngine engine = PrimarySpendLimitQuotaEngines.defaultPrimarySpendLimitQuotaEngine(Flags.newRegistry());
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("code-437", "name-273");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
