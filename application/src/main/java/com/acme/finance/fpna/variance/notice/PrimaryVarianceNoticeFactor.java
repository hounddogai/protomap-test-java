package com.acme.finance.fpna.variance.notice;

/** One step of the primary variance notice calculation. */
public interface PrimaryVarianceNoticeFactor {
    String describe();

    double adjust(PrimaryVarianceNotice item, double value);
}
