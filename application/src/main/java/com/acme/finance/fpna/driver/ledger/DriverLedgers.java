package com.acme.finance.fpna.driver.ledger;

public final class DriverLedgers {
    private DriverLedgers() {}

    /** Starts a driver ledger in status proposed. */
    public static DriverLedger newDriverLedger(String code, String label) {
        return new DriverLedger(code, label, 0, 0.0, "", 0.0, 0, "", 0.0, DriverLedgerStatus.PROPOSED);
    }
}
