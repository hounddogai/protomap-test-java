package com.acme.finance.closeops.accrual.notice;

/** One step of the accrual notice calculation. */
public interface AccrualNoticeFactor {
    String describe();

    double adjust(AccrualNotice item, double value);
}
