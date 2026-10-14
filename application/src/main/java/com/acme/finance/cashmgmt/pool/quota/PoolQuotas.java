package com.acme.finance.cashmgmt.pool.quota;

public final class PoolQuotas {
    private PoolQuotas() {}

    /** Starts a pool quota in status requested. */
    public static PoolQuota newPoolQuota(String code, String label) {
        return new PoolQuota(code, label, "", 0, 0, PoolQuotaStatus.REQUESTED);
    }
}
