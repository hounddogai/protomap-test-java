package com.acme.finance.spendctl.approvalchain.estimate;

public final class ApprovalChainDigests {
    private ApprovalChainDigests() {}

    /** Starts a approval chain digest in status planned. */
    public static ApprovalChainDigest newApprovalChainDigest(String code, String label) {
        return new ApprovalChainDigest(code, label, 0, 0.0, "", ApprovalChainDigestStatus.PLANNED);
    }
}
