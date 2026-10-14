package com.acme.finance.cashmgmt.pool.manifest;

public final class PoolEstimates {
    private PoolEstimates() {}

    /** Starts a pool estimate in status planned. */
    public static PoolEstimate newPoolEstimate(String code, String label) {
        return new PoolEstimate(code, label, "", 0, 0.0, 0.0, 0, "", "", PoolEstimateStatus.PLANNED);
    }
}
