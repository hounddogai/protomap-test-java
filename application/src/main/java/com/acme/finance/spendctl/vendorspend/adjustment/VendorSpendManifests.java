package com.acme.finance.spendctl.vendorspend.adjustment;

public final class VendorSpendManifests {
    private VendorSpendManifests() {}

    /** Starts a vendor spend manifest in status created. */
    public static VendorSpendManifest newVendorSpendManifest(String code, String title) {
        return new VendorSpendManifest(code, title, 0, 0, 0.0, VendorSpendManifestStatus.CREATED);
    }
}
