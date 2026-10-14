package com.acme.finance.taxops.taxreturn.batch;

/** One step of the tax return notice calculation. */
public interface TaxReturnNoticeStep {
    String describe();

    double adjust(TaxReturnNotice item, double value);
}
