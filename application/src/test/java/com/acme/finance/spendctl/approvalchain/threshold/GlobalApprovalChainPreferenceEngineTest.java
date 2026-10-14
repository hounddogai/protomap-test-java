package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalApprovalChainPreferenceEngine engine = GlobalApprovalChainPreferenceEngines.defaultGlobalApprovalChainPreferenceEngine();
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("code-24", "name-752");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
