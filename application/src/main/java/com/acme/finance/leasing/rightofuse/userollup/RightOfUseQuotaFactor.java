package com.acme.finance.leasing.rightofuse.userollup;

/** One step of the right of use quota calculation. */
public interface RightOfUseQuotaFactor {
    String describe();

    double adjust(RightOfUseQuota item, double value);
}
