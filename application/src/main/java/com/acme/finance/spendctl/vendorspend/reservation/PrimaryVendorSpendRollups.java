package com.acme.finance.spendctl.vendorspend.reservation;

public final class PrimaryVendorSpendRollups {
    private PrimaryVendorSpendRollups() {}

    /** Starts a primary vendor spend rollup in status requested. */
    public static PrimaryVendorSpendRollup newPrimaryVendorSpendRollup(String code, String label) {
        return new PrimaryVendorSpendRollup(
                code,
                label,
                "",
                0.0,
                0.0,
                "",
                "",
                PrimaryVendorSpendRollupStatus.REQUESTED);
    }
}
