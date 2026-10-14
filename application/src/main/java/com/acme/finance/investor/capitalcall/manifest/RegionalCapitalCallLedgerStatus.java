package com.acme.finance.investor.capitalcall.manifest;

/** Where a regional capital call ledger is in its life cycle. */
public enum RegionalCapitalCallLedgerStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalCapitalCallLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
