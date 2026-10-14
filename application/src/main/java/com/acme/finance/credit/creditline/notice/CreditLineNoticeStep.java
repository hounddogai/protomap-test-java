package com.acme.finance.credit.creditline.notice;

/** One step of the credit line notice calculation. */
public interface CreditLineNoticeStep {
    String describe();

    double adjust(CreditLineNotice item, double value);
}
