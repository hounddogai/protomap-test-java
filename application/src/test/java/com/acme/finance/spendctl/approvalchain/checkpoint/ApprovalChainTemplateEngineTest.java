package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainTemplateEngine engine = ApprovalChainTemplateEngines.defaultApprovalChainTemplateEngine(Flags.newRegistry());
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("code-49", "name-970");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
