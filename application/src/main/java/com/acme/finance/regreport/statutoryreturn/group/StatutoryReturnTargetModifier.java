package com.acme.finance.regreport.statutoryreturn.group;

/** One step of the statutory return target calculation. */
public interface StatutoryReturnTargetModifier {
    String describe();

    double adjust(StatutoryReturnTarget item, double value);
}
