package com.acme.finance.regreport.template.audit;

/** Where a template mapping is in its life cycle. */
public enum TemplateMappingStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TemplateMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
