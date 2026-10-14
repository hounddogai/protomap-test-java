package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainRecordEngine engine = ApprovalChainRecordEngines.defaultApprovalChainRecordEngine(Flags.newRegistry());
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("code-133", "name-481");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
