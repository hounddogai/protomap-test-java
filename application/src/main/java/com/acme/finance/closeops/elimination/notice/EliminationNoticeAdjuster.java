package com.acme.finance.closeops.elimination.notice;

/** One step of the elimination notice calculation. */
public interface EliminationNoticeAdjuster {
    String describe();

    double adjust(EliminationNotice item, double value);
}
