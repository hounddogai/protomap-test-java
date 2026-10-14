package com.acme.finance.leasing.rightofuse.proposal;

/** One step of the adaptive right of use quota calculation. */
public interface AdaptiveRightOfUseQuotaStep {
    String describe();

    double adjust(AdaptiveRightOfUseQuota item, double value);
}
