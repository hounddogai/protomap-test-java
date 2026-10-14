package com.acme.finance.spendctl.receipt.rule;

/** One step of the receipt rule calculation. */
public interface ReceiptRuleModifier {
    String describe();

    double adjust(ReceiptRule item, double value);
}
