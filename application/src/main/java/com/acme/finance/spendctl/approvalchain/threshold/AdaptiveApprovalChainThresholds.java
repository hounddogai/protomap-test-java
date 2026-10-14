package com.acme.finance.spendctl.approvalchain.threshold;

public final class AdaptiveApprovalChainThresholds {
    private AdaptiveApprovalChainThresholds() {}

    /** Starts a adaptive approval chain threshold in status planned. */
    public static AdaptiveApprovalChainThreshold newAdaptiveApprovalChainThreshold(String code, String name) {
        return new AdaptiveApprovalChainThreshold(
                code,
                name,
                "",
                0,
                "",
                0.0,
                "",
                0,
                0.0,
                AdaptiveApprovalChainThresholdStatus.PLANNED);
    }
}
