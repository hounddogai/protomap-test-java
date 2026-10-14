package com.acme.finance.regreport.template.preference;

/** Where a template threshold is in its life cycle. */
public enum TemplateThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TemplateThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
