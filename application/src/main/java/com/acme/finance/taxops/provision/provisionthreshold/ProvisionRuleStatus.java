package com.acme.finance.taxops.provision.provisionthreshold;

/** Where a provision rule is in its life cycle. */
public enum ProvisionRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ProvisionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
