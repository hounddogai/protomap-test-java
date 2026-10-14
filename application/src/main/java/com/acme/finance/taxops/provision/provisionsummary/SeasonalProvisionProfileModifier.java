package com.acme.finance.taxops.provision.provisionsummary;

/** One step of the seasonal provision profile calculation. */
public interface SeasonalProvisionProfileModifier {
    String describe();

    double adjust(SeasonalProvisionProfile item, double value);
}
