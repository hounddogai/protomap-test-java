package com.acme.finance.taxops.provision.provisionpreference;

/** One step of the rolling provision preference calculation. */
public interface RollingProvisionPreferenceModifier {
    String describe();

    double adjust(RollingProvisionPreference item, double value);
}
