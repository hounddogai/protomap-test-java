package com.acme.finance.taxops.filing.segment;

/** One step of the scheduled filing notice calculation. */
public interface ScheduledFilingNoticeAdjuster {
    String describe();

    double adjust(ScheduledFilingNotice item, double value);
}
