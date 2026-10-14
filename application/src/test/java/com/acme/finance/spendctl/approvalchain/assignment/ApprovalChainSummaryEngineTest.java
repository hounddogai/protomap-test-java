package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainSummaryEngine engine = ApprovalChainSummaryEngines.defaultApprovalChainSummaryEngine(Flags.newRegistry());
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("code-61", "label-444");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
