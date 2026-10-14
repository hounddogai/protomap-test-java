package com.acme.finance.leasing.rightofuse.useplan;

/** One step of the primary right of use quota calculation. */
public interface PrimaryRightOfUseQuotaAdjuster {
    String describe();

    double adjust(PrimaryRightOfUseQuota item, double value);
}
