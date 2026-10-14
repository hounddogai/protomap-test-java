package com.acme.finance.credit.limitbreach.recorditem;

/** One step of the limit breach draft calculation. */
public interface LimitBreachDraftFactor {
    String describe();

    double adjust(LimitBreachDraft item, double value);
}
