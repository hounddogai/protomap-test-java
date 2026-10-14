package com.acme.finance.taxops.provision.window;

/** Where a provision policy is in its life cycle. */
public enum ProvisionPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ProvisionPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
