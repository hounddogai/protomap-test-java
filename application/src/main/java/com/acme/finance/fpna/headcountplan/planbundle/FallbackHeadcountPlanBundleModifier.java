package com.acme.finance.fpna.headcountplan.planbundle;

/** One step of the fallback headcount plan bundle calculation. */
public interface FallbackHeadcountPlanBundleModifier {
    String describe();

    double adjust(FallbackHeadcountPlanBundle item, double value);
}
