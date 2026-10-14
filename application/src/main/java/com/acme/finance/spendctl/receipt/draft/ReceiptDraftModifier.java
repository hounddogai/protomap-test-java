package com.acme.finance.spendctl.receipt.draft;

/** One step of the receipt draft calculation. */
public interface ReceiptDraftModifier {
    String describe();

    double adjust(ReceiptDraft item, double value);
}
