package com.acme.finance.credit.limitbreach.recorditem;

/** Where a limit breach draft is in its life cycle. */
public enum LimitBreachDraftStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LimitBreachDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
