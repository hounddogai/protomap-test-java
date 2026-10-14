package com.acme.finance.regreport.filing.filingsummary;

/** One step of the strict filing notice calculation. */
public interface StrictFilingNoticeStep {
    String describe();

    double adjust(StrictFilingNotice item, double value);
}
