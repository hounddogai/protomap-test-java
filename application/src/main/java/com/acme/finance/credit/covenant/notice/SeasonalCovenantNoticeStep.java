package com.acme.finance.credit.covenant.notice;

/** One step of the seasonal covenant notice calculation. */
public interface SeasonalCovenantNoticeStep {
    String describe();

    double adjust(SeasonalCovenantNotice item, double value);
}
