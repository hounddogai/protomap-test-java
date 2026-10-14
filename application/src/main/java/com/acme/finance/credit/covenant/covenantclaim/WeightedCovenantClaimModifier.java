package com.acme.finance.credit.covenant.covenantclaim;

/** One step of the weighted covenant claim calculation. */
public interface WeightedCovenantClaimModifier {
    String describe();

    double adjust(WeightedCovenantClaim item, double value);
}
