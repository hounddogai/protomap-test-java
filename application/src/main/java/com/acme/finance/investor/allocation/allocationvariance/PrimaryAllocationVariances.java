package com.acme.finance.investor.allocation.allocationvariance;

public final class PrimaryAllocationVariances {
    private PrimaryAllocationVariances() {}

    /** Starts a primary allocation variance in status open. */
    public static PrimaryAllocationVariance newPrimaryAllocationVariance(String code, String name) {
        return new PrimaryAllocationVariance(code, name, 0.0, 0.0, "", PrimaryAllocationVarianceStatus.OPEN);
    }
}
