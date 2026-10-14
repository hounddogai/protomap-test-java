package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientApprovalChainSlotWorkflows {
    private LenientApprovalChainSlotWorkflows() {}

    public static LenientApprovalChainSlotService newLenientApprovalChainSlotService(LenientApprovalChainSlotStore store, Clock clock) {
        return new LenientApprovalChainSlotService(
                store,
                LenientApprovalChainSlotRules.defaultLenientApprovalChainSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
