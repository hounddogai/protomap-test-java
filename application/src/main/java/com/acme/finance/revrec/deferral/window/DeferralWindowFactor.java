package com.acme.finance.revrec.deferral.window;

/** One step of the deferral window calculation. */
public interface DeferralWindowFactor {
    String describe();

    double adjust(DeferralWindow item, double value);
}
