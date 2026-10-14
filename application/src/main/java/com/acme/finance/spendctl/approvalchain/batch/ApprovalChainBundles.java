package com.acme.finance.spendctl.approvalchain.batch;

public final class ApprovalChainBundles {
    private ApprovalChainBundles() {}

    /** Starts a approval chain bundle in status open. */
    public static ApprovalChainBundle newApprovalChainBundle(String code, String label) {
        return new ApprovalChainBundle(code, label, "", 0.0, "", 0, 0.0, ApprovalChainBundleStatus.OPEN);
    }
}
