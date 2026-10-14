package com.acme.finance.leasing.renewal.proposal;

public final class WeightedRenewalOverrides {
    private WeightedRenewalOverrides() {}

    /** Starts a weighted renewal override in status planned. */
    public static WeightedRenewalOverride newWeightedRenewalOverride(String code, String name) {
        return new WeightedRenewalOverride(code, name, "", 0.0, "", "", WeightedRenewalOverrideStatus.PLANNED);
    }
}
