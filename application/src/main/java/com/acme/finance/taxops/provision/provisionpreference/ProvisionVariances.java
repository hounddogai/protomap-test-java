package com.acme.finance.taxops.provision.provisionpreference;

public final class ProvisionVariances {
    private ProvisionVariances() {}

    /** Starts a provision variance in status requested. */
    public static ProvisionVariance newProvisionVariance(String code, String title) {
        return new ProvisionVariance(code, title, 0, 0.0, false, "", "", 0, "", "", ProvisionVarianceStatus.REQUESTED);
    }
}
