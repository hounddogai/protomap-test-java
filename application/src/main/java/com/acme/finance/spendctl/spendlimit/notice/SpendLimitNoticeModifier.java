package com.acme.finance.spendctl.spendlimit.notice;

/** One step of the spend limit notice calculation. */
public interface SpendLimitNoticeModifier {
    String describe();

    double adjust(SpendLimitNotice item, double value);
}
