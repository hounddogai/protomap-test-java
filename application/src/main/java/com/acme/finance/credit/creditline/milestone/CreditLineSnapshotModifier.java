package com.acme.finance.credit.creditline.milestone;

/** One step of the credit line snapshot calculation. */
public interface CreditLineSnapshotModifier {
    String describe();

    double adjust(CreditLineSnapshot item, double value);
}
