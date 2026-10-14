package com.acme.finance.cashmgmt.sweep.target;

/** One step of the pending sweep notice calculation. */
public interface PendingSweepNoticeModifier {
    String describe();

    double adjust(PendingSweepNotice item, double value);
}
