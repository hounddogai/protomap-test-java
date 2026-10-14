package com.acme.finance.spendctl.vendorspend.adjustment;

/** One step of the vendor spend manifest calculation. */
public interface VendorSpendManifestModifier {
    String describe();

    double adjust(VendorSpendManifest item, double value);
}
