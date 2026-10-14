package com.acme.finance.cashmgmt.pool.budget;

public final class PoolTiers {
    private PoolTiers() {}

    /** Starts a pool tier in status planned. */
    public static PoolTier newPoolTier(String code, String label) {
        return new PoolTier(code, label, 0.0, 0, 0.0, 0, PoolTierStatus.PLANNED);
    }
}
