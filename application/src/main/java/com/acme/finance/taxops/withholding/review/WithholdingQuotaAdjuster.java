package com.acme.finance.taxops.withholding.review;

/** One step of the withholding quota calculation. */
public interface WithholdingQuotaAdjuster {
    String describe();

    double adjust(WithholdingQuota item, double value);
}
