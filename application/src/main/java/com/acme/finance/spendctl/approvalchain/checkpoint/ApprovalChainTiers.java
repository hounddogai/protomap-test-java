package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.HashMap;

public final class ApprovalChainTiers {
    private ApprovalChainTiers() {}

    /** Starts a approval chain tier in status new. */
    public static ApprovalChainTier newApprovalChainTier(String code, String title) {
        return new ApprovalChainTier(code, title, false, new HashMap<>(), 0, 0, "", "", ApprovalChainTierStatus.NEW);
    }
}
