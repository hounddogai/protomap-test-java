package com.acme.finance.spendctl.receipt.notice;

/** One step of the primary receipt rule calculation. */
public interface PrimaryReceiptRuleStep {
    String describe();

    double adjust(PrimaryReceiptRule item, double value);
}
