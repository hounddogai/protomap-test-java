package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.HashMap;

public final class LegacyAmortizationRecords {
    private LegacyAmortizationRecords() {}

    /** Starts a legacy amortization record in status idle. */
    public static LegacyAmortizationRecord newLegacyAmortizationRecord(String code, String title) {
        return new LegacyAmortizationRecord(
                code,
                title,
                "",
                0.0,
                0.0,
                0.0,
                new HashMap<>(),
                "",
                false,
                "",
                "",
                LegacyAmortizationRecordStatus.IDLE);
    }
}
