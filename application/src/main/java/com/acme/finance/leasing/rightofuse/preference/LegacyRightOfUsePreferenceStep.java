package com.acme.finance.leasing.rightofuse.preference;

/** One step of the legacy right of use preference calculation. */
public interface LegacyRightOfUsePreferenceStep {
    String describe();

    double adjust(LegacyRightOfUsePreference item, double value);
}
