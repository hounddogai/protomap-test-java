package com.acme.finance.credit.collateral.batch;

/** One step of the scheduled collateral notice calculation. */
public interface ScheduledCollateralNoticeModifier {
    String describe();

    double adjust(ScheduledCollateralNotice item, double value);
}
