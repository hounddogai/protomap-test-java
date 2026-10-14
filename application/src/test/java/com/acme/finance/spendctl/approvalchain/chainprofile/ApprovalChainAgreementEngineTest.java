package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainAgreementEngine engine = ApprovalChainAgreementEngines.defaultApprovalChainAgreementEngine(Flags.newRegistry());
        ApprovalChainAgreement item = ApprovalChainAgreements.newApprovalChainAgreement("code-751", "name-234");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
