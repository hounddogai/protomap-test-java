package com.acme.finance.spendctl.approvalchain.recorditem;

public final class LegacyApprovalChainSegments {
    private LegacyApprovalChainSegments() {}

    /** Starts a legacy approval chain segment in status planned. */
    public static LegacyApprovalChainSegment newLegacyApprovalChainSegment(String code, String label) {
        return new LegacyApprovalChainSegment(
                code,
                label,
                "",
                "",
                0,
                "",
                0,
                0.0,
                LegacyApprovalChainSegmentStatus.PLANNED);
    }
}
