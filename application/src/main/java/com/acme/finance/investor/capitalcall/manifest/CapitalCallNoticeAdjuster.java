package com.acme.finance.investor.capitalcall.manifest;

/** One step of the capital call notice calculation. */
public interface CapitalCallNoticeAdjuster {
    String describe();

    double adjust(CapitalCallNotice item, double value);
}
