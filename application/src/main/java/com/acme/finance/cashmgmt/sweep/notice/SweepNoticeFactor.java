package com.acme.finance.cashmgmt.sweep.notice;

/** One step of the sweep notice calculation. */
public interface SweepNoticeFactor {
    String describe();

    double adjust(SweepNotice item, double value);
}
