package com.acme.finance.fpna.headcountplan.bundle;

/** One step of the lenient headcount plan bundle calculation. */
public interface LenientHeadcountPlanBundleModifier {
    String describe();

    double adjust(LenientHeadcountPlanBundle item, double value);
}
