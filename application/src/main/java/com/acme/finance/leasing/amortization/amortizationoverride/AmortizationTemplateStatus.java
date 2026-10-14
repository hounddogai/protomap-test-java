package com.acme.finance.leasing.amortization.amortizationoverride;

/** Where a amortization template is in its life cycle. */
public enum AmortizationTemplateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AmortizationTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
