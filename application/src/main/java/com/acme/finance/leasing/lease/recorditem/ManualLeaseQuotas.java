package com.acme.finance.leasing.lease.recorditem;

public final class ManualLeaseQuotas {
    private ManualLeaseQuotas() {}

    /** Starts a manual lease quota in status new. */
    public static ManualLeaseQuota newManualLeaseQuota(String code, String title) {
        return new ManualLeaseQuota(code, title, 0, "", 0, false, 0, 0.0, 0, 0.0, "", ManualLeaseQuotaStatus.NEW);
    }
}
