package com.acme.finance.credit.exposure.overrideitem;

/** Where a exposure template is in its life cycle. */
public enum ExposureTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ExposureTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
