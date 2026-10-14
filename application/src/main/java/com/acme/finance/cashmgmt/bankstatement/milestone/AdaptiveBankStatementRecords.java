package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.HashMap;

public final class AdaptiveBankStatementRecords {
    private AdaptiveBankStatementRecords() {}

    /** Starts a adaptive bank statement record in status idle. */
    public static AdaptiveBankStatementRecord newAdaptiveBankStatementRecord(String code, String name) {
        return new AdaptiveBankStatementRecord(
                code,
                name,
                0.0,
                0.0,
                "",
                new HashMap<>(),
                AdaptiveBankStatementRecordStatus.IDLE);
    }
}
