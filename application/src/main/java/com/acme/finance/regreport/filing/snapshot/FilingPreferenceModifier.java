package com.acme.finance.regreport.filing.snapshot;

/** One step of the filing preference calculation. */
public interface FilingPreferenceModifier {
    String describe();

    double adjust(FilingPreference item, double value);
}
