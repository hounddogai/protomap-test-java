package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;

public final class GlobalApprovalChainNotices {
    private GlobalApprovalChainNotices() {}

    /** Starts a global approval chain notice in status requested. */
    public static GlobalApprovalChainNotice newGlobalApprovalChainNotice(String code, String title) {
        return new GlobalApprovalChainNotice(
                code,
                title,
                "",
                "",
                "",
                new ArrayList<>(),
                "",
                "",
                false,
                false,
                0.0,
                GlobalApprovalChainNoticeStatus.REQUESTED);
    }
}
