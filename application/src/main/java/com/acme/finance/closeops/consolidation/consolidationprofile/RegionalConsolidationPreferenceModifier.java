package com.acme.finance.closeops.consolidation.consolidationprofile;

/** One step of the regional consolidation preference calculation. */
public interface RegionalConsolidationPreferenceModifier {
    String describe();

    double adjust(RegionalConsolidationPreference item, double value);
}
