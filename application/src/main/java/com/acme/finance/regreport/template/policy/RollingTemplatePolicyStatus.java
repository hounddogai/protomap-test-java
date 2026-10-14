package com.acme.finance.regreport.template.policy;

/** Where a rolling template policy is in its life cycle. */
public enum RollingTemplatePolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RollingTemplatePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
