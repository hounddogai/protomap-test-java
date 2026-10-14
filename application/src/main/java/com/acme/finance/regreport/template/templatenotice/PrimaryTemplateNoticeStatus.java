package com.acme.finance.regreport.template.templatenotice;

/** Where a primary template notice is in its life cycle. */
public enum PrimaryTemplateNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryTemplateNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
