package com.acme.finance.spendctl.vendorspend.summary;

public final class VendorSpendAssignments {
    private VendorSpendAssignments() {}

    /** Starts a vendor spend assignment in status planned. */
    public static VendorSpendAssignment newVendorSpendAssignment(String code, String title) {
        return new VendorSpendAssignment(
                code,
                title,
                "",
                0.0,
                0,
                "",
                false,
                0,
                false,
                VendorSpendAssignmentStatus.PLANNED);
    }
}
