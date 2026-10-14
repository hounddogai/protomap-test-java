package com.acme.finance.cashmgmt.sweep.policy;

/** One step of the adaptive sweep policy calculation. */
public interface AdaptiveSweepPolicyModifier {
    String describe();

    double adjust(AdaptiveSweepPolicy item, double value);
}
