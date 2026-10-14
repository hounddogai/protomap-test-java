package com.acme.finance.fpna.headcountplan.planledger;

/** One step of the headcount plan bundle calculation. */
public interface HeadcountPlanBundleStep {
    String describe();

    double adjust(HeadcountPlanBundle item, double value);
}
