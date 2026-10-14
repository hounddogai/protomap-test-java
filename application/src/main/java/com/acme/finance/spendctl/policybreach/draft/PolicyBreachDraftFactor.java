package com.acme.finance.spendctl.policybreach.draft;

/** One step of the policy breach draft calculation. */
public interface PolicyBreachDraftFactor {
    String describe();

    double adjust(PolicyBreachDraft item, double value);
}
