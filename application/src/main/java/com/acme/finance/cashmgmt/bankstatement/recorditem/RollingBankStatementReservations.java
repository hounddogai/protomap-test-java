package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.HashMap;

public final class RollingBankStatementReservations {
    private RollingBankStatementReservations() {}

    /** Starts a rolling bank statement reservation in status idle. */
    public static RollingBankStatementReservation newRollingBankStatementReservation(String code, String name) {
        return new RollingBankStatementReservation(
                code,
                name,
                new HashMap<>(),
                "",
                0.0,
                false,
                RollingBankStatementReservationStatus.IDLE);
    }
}
