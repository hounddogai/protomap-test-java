package com.acme.finance.leasing.renewal.group;

/** One step of the tiered renewal group calculation. */
public interface TieredRenewalGroupModifier {
    String describe();

    double adjust(TieredRenewalGroup item, double value);
}
