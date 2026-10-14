package com.acme.finance.taxops.provision.threshold;

public final class ProvisionThresholds {
    private ProvisionThresholds() {}

    /** Starts a provision threshold in status created. */
    public static ProvisionThreshold newProvisionThreshold(String code, String name) {
        return new ProvisionThreshold(code, name, "", "", "", false, 0.0, ProvisionThresholdStatus.CREATED);
    }
}
