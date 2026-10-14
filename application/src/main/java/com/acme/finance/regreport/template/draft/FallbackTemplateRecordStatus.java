package com.acme.finance.regreport.template.draft;

/** Where a fallback template record is in its life cycle. */
public enum FallbackTemplateRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackTemplateRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
