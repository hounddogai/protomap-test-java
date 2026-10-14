package com.acme.finance.leasing.amortization.notice;

/** One step of the amortization notice calculation. */
public interface AmortizationNoticeAdjuster {
    String describe();

    double adjust(AmortizationNotice item, double value);
}
