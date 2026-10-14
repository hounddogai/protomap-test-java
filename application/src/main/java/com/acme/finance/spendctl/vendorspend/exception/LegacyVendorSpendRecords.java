package com.acme.finance.spendctl.vendorspend.exception;

public final class LegacyVendorSpendRecords {
    private LegacyVendorSpendRecords() {}

    /** Starts a legacy vendor spend record in status proposed. */
    public static LegacyVendorSpendRecord newLegacyVendorSpendRecord(String code, String title) {
        return new LegacyVendorSpendRecord(
                code,
                title,
                false,
                0.0,
                false,
                0,
                0.0,
                "",
                "",
                LegacyVendorSpendRecordStatus.PROPOSED);
    }
}
