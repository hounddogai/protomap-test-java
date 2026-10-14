package com.acme.finance.spendctl.vendorspend.rollup;

public final class PrimaryVendorSpendSlots {
    private PrimaryVendorSpendSlots() {}

    /** Starts a primary vendor spend slot in status planned. */
    public static PrimaryVendorSpendSlot newPrimaryVendorSpendSlot(String code, String label) {
        return new PrimaryVendorSpendSlot(code, label, 0.0, 0.0, 0, PrimaryVendorSpendSlotStatus.PLANNED);
    }
}
