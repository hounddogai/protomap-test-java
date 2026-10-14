package com.acme.finance.regreport.template.notice;

/** Where a manual template item is in its life cycle. */
public enum ManualTemplateItemStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualTemplateItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
