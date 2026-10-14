package com.acme.finance.spendctl.vendorspend.spendmilestone;

public final class DefaultVendorSpendGroups {
    private DefaultVendorSpendGroups() {}

    /** Starts a default vendor spend group in status draft. */
    public static DefaultVendorSpendGroup newDefaultVendorSpendGroup(String code, String name) {
        return new DefaultVendorSpendGroup(
                code,
                name,
                0,
                0.0,
                0,
                "",
                "",
                "",
                "",
                0.0,
                DefaultVendorSpendGroupStatus.DRAFT);
    }
}
