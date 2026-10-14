package com.acme.finance.spendctl.vendorspend.ledger;

public final class VendorSpendAllocations {
    private VendorSpendAllocations() {}

    /** Starts a vendor spend allocation in status created. */
    public static VendorSpendAllocation newVendorSpendAllocation(String code, String label) {
        return new VendorSpendAllocation(
                code,
                label,
                0.0,
                0,
                "",
                "",
                "",
                false,
                0.0,
                VendorSpendAllocationStatus.CREATED);
    }
}
