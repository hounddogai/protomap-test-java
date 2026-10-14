package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

/** One step of the seasonal statutory return bundle calculation. */
public interface SeasonalStatutoryReturnBundleModifier {
    String describe();

    double adjust(SeasonalStatutoryReturnBundle item, double value);
}
