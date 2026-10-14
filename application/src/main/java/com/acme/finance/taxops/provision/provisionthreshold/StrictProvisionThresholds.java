package com.acme.finance.taxops.provision.provisionthreshold;

public final class StrictProvisionThresholds {
    private StrictProvisionThresholds() {}

    /** Starts a strict provision threshold in status requested. */
    public static StrictProvisionThreshold newStrictProvisionThreshold(String code, String name) {
        return new StrictProvisionThreshold(
                code,
                name,
                0,
                "",
                0,
                0.0,
                false,
                "",
                StrictProvisionThresholdStatus.REQUESTED);
    }
}
