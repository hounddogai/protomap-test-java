package com.acme.finance.fpna.planversion.versionrollup;

/** One step of the legacy plan version rollup calculation. */
public interface LegacyPlanVersionRollupModifier {
    String describe();

    double adjust(LegacyPlanVersionRollup item, double value);
}
