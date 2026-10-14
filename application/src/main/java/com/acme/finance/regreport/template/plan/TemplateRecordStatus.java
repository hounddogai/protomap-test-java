package com.acme.finance.regreport.template.plan;

/** Where a template record is in its life cycle. */
public enum TemplateRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TemplateRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
