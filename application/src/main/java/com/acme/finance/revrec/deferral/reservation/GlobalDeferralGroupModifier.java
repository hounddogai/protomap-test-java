package com.acme.finance.revrec.deferral.reservation;

/** One step of the global deferral group calculation. */
public interface GlobalDeferralGroupModifier {
    String describe();

    double adjust(GlobalDeferralGroup item, double value);
}
