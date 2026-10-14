package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

/** One step of the adaptive policy breach window calculation. */
public interface AdaptivePolicyBreachWindowStep {
    String describe();

    double adjust(AdaptivePolicyBreachWindow item, double value);
}
