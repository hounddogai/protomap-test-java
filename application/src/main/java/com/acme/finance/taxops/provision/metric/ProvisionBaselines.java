package com.acme.finance.taxops.provision.metric;

public final class ProvisionBaselines {
    private ProvisionBaselines() {}

    /** Starts a provision baseline in status new. */
    public static ProvisionBaseline newProvisionBaseline(String code, String name) {
        return new ProvisionBaseline(code, name, false, 0, 0.0, 0, 0.0, ProvisionBaselineStatus.NEW);
    }
}
