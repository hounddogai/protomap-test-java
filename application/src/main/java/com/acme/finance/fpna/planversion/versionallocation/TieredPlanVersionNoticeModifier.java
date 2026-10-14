package com.acme.finance.fpna.planversion.versionallocation;

/** One step of the tiered plan version notice calculation. */
public interface TieredPlanVersionNoticeModifier {
    String describe();

    double adjust(TieredPlanVersionNotice item, double value);
}
