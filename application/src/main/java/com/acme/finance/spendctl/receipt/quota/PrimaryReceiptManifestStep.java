package com.acme.finance.spendctl.receipt.quota;

/** One step of the primary receipt manifest calculation. */
public interface PrimaryReceiptManifestStep {
    String describe();

    double adjust(PrimaryReceiptManifest item, double value);
}
