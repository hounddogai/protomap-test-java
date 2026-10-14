package com.acme.finance.regreport.template.exception;

/** Where a regional template digest is in its life cycle. */
public enum RegionalTemplateDigestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalTemplateDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
