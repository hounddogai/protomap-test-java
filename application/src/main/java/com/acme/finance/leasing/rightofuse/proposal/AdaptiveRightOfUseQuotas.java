package com.acme.finance.leasing.rightofuse.proposal;

public final class AdaptiveRightOfUseQuotas {
    private AdaptiveRightOfUseQuotas() {}

    /** Starts a adaptive right of use quota in status open. */
    public static AdaptiveRightOfUseQuota newAdaptiveRightOfUseQuota(String code, String title) {
        return new AdaptiveRightOfUseQuota(code, title, "", 0, 0.0, 0.0, AdaptiveRightOfUseQuotaStatus.OPEN);
    }
}
