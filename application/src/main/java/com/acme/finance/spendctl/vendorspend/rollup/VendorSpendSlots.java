package com.acme.finance.spendctl.vendorspend.rollup;

public final class VendorSpendSlots {
    private VendorSpendSlots() {}

    /** Starts a vendor spend slot in status proposed. */
    public static VendorSpendSlot newVendorSpendSlot(String code, String label) {
        return new VendorSpendSlot(code, label, 0.0, "", 0, 0.0, "", 0.0, 0.0, 0.0, VendorSpendSlotStatus.PROPOSED);
    }
}
