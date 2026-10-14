package com.acme.finance.leasing.rightofuse.useplan;

public final class PrimaryRightOfUseQuotas {
    private PrimaryRightOfUseQuotas() {}

    /** Starts a primary right of use quota in status idle. */
    public static PrimaryRightOfUseQuota newPrimaryRightOfUseQuota(String code, String label) {
        return new PrimaryRightOfUseQuota(
                code,
                label,
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                "",
                false,
                PrimaryRightOfUseQuotaStatus.IDLE);
    }
}
