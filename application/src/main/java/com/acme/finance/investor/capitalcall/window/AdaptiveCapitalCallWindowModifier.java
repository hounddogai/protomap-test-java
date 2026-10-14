package com.acme.finance.investor.capitalcall.window;

/** One step of the adaptive capital call window calculation. */
public interface AdaptiveCapitalCallWindowModifier {
    String describe();

    double adjust(AdaptiveCapitalCallWindow item, double value);
}
