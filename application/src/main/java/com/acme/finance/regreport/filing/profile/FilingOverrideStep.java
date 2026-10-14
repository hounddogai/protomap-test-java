package com.acme.finance.regreport.filing.profile;

/** One step of the filing override calculation. */
public interface FilingOverrideStep {
    String describe();

    double adjust(FilingOverride item, double value);
}
