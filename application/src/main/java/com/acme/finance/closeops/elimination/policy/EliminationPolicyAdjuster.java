package com.acme.finance.closeops.elimination.policy;

/** One step of the elimination policy calculation. */
public interface EliminationPolicyAdjuster {
    String describe();

    double adjust(EliminationPolicy item, double value);
}
