package com.acme.finance.cashmgmt.sweep.policy;

/** One step of the primary sweep policy calculation. */
public interface PrimarySweepPolicyStep {
    String describe();

    double adjust(PrimarySweepPolicy item, double value);
}
