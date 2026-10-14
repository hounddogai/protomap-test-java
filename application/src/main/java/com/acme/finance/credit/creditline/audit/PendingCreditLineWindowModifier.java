package com.acme.finance.credit.creditline.audit;

/** One step of the pending credit line window calculation. */
public interface PendingCreditLineWindowModifier {
    String describe();

    double adjust(PendingCreditLineWindow item, double value);
}
