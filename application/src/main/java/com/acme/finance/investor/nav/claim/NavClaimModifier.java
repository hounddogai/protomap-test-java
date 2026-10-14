package com.acme.finance.investor.nav.claim;

/** One step of the nav claim calculation. */
public interface NavClaimModifier {
    String describe();

    double adjust(NavClaim item, double value);
}
