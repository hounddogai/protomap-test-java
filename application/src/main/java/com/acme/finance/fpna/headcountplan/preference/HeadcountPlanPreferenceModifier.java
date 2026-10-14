package com.acme.finance.fpna.headcountplan.preference;

/** One step of the headcount plan preference calculation. */
public interface HeadcountPlanPreferenceModifier {
    String describe();

    double adjust(HeadcountPlanPreference item, double value);
}
