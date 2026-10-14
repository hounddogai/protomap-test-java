package com.acme.finance.regreport.statutoryreturn.digest;

/** One step of the regional statutory return target calculation. */
public interface RegionalStatutoryReturnTargetAdjuster {
    String describe();

    double adjust(RegionalStatutoryReturnTarget item, double value);
}
