package com.acme.finance.spendctl.receipt.allocation;

/** Where a receipt allocation is in its life cycle. */
public enum ReceiptAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReceiptAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
