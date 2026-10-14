package com.acme.finance.regreport.statutoryreturn.returngroup;

/** One step of the seasonal statutory return group calculation. */
public interface SeasonalStatutoryReturnGroupFactor {
    String describe();

    double adjust(SeasonalStatutoryReturnGroup item, double value);
}
