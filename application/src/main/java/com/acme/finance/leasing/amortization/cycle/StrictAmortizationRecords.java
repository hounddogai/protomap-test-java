package com.acme.finance.leasing.amortization.cycle;

public final class StrictAmortizationRecords {
    private StrictAmortizationRecords() {}

    /** Starts a strict amortization record in status created. */
    public static StrictAmortizationRecord newStrictAmortizationRecord(String code, String title) {
        return new StrictAmortizationRecord(
                code,
                title,
                "",
                0,
                0,
                0.0,
                false,
                "",
                "",
                StrictAmortizationRecordStatus.CREATED);
    }
}
