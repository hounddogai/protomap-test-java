package com.acme.finance.fpna.planversion.preference;

/** One step of the global plan version preference calculation. */
public interface GlobalPlanVersionPreferenceFactor {
    String describe();

    double adjust(GlobalPlanVersionPreference item, double value);
}
