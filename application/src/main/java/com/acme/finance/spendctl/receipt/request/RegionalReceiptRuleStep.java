package com.acme.finance.spendctl.receipt.request;

/** One step of the regional receipt rule calculation. */
public interface RegionalReceiptRuleStep {
    String describe();

    double adjust(RegionalReceiptRule item, double value);
}
