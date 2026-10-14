package com.acme.finance.leasing.renewal.forecast;

/** One step of the renewal notice calculation. */
public interface RenewalNoticeAdjuster {
    String describe();

    double adjust(RenewalNotice item, double value);
}
