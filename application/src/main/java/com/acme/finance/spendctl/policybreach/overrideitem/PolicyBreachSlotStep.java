package com.acme.finance.spendctl.policybreach.overrideitem;

/** One step of the policy breach slot calculation. */
public interface PolicyBreachSlotStep {
    String describe();

    double adjust(PolicyBreachSlot item, double value);
}
