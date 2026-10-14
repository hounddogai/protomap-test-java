package com.acme.finance.taxops.provision.window;

public final class ProvisionPolicies {
    private ProvisionPolicies() {}

    /** Starts a provision policy in status requested. */
    public static ProvisionPolicy newProvisionPolicy(String code, String title) {
        return new ProvisionPolicy(code, title, 0.0, 0, 0, ProvisionPolicyStatus.REQUESTED);
    }
}
