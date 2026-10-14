package com.acme.finance.spendctl.receipt.rule;

/** One step of the receipt manifest calculation. */
public interface ReceiptManifestModifier {
    String describe();

    double adjust(ReceiptManifest item, double value);
}
