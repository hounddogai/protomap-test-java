package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;

public final class ApprovalChainMappings {
    private ApprovalChainMappings() {}

    /** Starts a approval chain mapping in status proposed. */
    public static ApprovalChainMapping newApprovalChainMapping(String code, String name) {
        return new ApprovalChainMapping(
                code,
                name,
                "",
                new ArrayList<>(),
                "",
                "",
                0,
                ApprovalChainMappingStatus.PROPOSED);
    }
}
