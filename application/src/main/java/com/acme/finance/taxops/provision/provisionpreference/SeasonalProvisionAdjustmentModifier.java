package com.acme.finance.taxops.provision.provisionpreference;

/** One step of the seasonal provision adjustment calculation. */
public interface SeasonalProvisionAdjustmentModifier {
    String describe();

    double adjust(SeasonalProvisionAdjustment item, double value);
}
