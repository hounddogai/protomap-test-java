package com.acme.finance.leasing.lease.threshold;

public final class LeaseQuotas {
    private LeaseQuotas() {}

    /** Starts a lease quota in status draft. */
    public static LeaseQuota newLeaseQuota(String code, String label) {
        return new LeaseQuota(code, label, "", "", 0.0, LeaseQuotaStatus.DRAFT);
    }
}
