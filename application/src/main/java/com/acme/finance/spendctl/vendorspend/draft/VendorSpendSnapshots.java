package com.acme.finance.spendctl.vendorspend.draft;

public final class VendorSpendSnapshots {
    private VendorSpendSnapshots() {}

    /** Starts a vendor spend snapshot in status proposed. */
    public static VendorSpendSnapshot newVendorSpendSnapshot(String code, String label) {
        return new VendorSpendSnapshot(code, label, 0.0, "", 0, 0.0, "", 0, VendorSpendSnapshotStatus.PROPOSED);
    }
}
