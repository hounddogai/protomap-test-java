package com.acme.finance.fpna.variance.draft;

/** One step of the variance notice calculation. */
public interface VarianceNoticeStep {
    String describe();

    double adjust(VarianceNotice item, double value);
}
