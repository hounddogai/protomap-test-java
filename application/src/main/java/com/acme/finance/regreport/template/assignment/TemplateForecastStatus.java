package com.acme.finance.regreport.template.assignment;

/** Where a template forecast is in its life cycle. */
public enum TemplateForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TemplateForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
