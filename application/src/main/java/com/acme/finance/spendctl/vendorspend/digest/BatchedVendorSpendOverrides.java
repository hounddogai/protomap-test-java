package com.acme.finance.spendctl.vendorspend.digest;

public final class BatchedVendorSpendOverrides {
    private BatchedVendorSpendOverrides() {}

    /** Starts a batched vendor spend override in status planned. */
    public static BatchedVendorSpendOverride newBatchedVendorSpendOverride(String code, String name) {
        return new BatchedVendorSpendOverride(
                code,
                name,
                "",
                0,
                "",
                0,
                "",
                "",
                0.0,
                BatchedVendorSpendOverrideStatus.PLANNED);
    }
}
