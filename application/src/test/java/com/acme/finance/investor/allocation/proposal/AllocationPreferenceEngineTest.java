package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationPreferenceEngine engine = AllocationPreferenceEngines.defaultAllocationPreferenceEngine(Flags.newRegistry());
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-397", "title-368");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
