package com.acme.finance.leasing.renewal.renewaldraft;

/** One step of the renewal preference calculation. */
public interface RenewalPreferenceModifier {
    String describe();

    double adjust(RenewalPreference item, double value);
}
