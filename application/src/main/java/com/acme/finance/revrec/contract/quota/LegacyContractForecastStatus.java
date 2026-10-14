package com.acme.finance.revrec.contract.quota;

/** Where a legacy contract forecast is in its life cycle. */
public enum LegacyContractForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyContractForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
