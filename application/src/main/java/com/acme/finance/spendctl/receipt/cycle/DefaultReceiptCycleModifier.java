package com.acme.finance.spendctl.receipt.cycle;

/** One step of the default receipt cycle calculation. */
public interface DefaultReceiptCycleModifier {
    String describe();

    double adjust(DefaultReceiptCycle item, double value);
}
