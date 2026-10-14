package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.HashMap;

public final class VendorSpendRecords {
    private VendorSpendRecords() {}

    /** Starts a vendor spend record in status proposed. */
    public static VendorSpendRecord newVendorSpendRecord(String code, String title) {
        return new VendorSpendRecord(
                code,
                title,
                0.0,
                "",
                0.0,
                new HashMap<>(),
                0.0,
                0,
                0.0,
                0,
                false,
                VendorSpendRecordStatus.PROPOSED);
    }
}
