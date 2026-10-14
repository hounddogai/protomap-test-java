package com.acme.finance.leasing.amortization.template;

/** Where a pending amortization template is in its life cycle. */
public enum PendingAmortizationTemplateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingAmortizationTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
