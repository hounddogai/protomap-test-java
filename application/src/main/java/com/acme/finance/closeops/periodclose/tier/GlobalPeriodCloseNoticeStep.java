package com.acme.finance.closeops.periodclose.tier;

/** One step of the global period close notice calculation. */
public interface GlobalPeriodCloseNoticeStep {
    String describe();

    double adjust(GlobalPeriodCloseNotice item, double value);
}
