package com.acme.finance.fpna.planversion.request;

/** One step of the manual plan version bundle calculation. */
public interface ManualPlanVersionBundleAdjuster {
    String describe();

    double adjust(ManualPlanVersionBundle item, double value);
}
