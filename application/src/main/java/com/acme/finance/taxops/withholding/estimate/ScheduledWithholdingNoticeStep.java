package com.acme.finance.taxops.withholding.estimate;

/** One step of the scheduled withholding notice calculation. */
public interface ScheduledWithholdingNoticeStep {
    String describe();

    double adjust(ScheduledWithholdingNotice item, double value);
}
