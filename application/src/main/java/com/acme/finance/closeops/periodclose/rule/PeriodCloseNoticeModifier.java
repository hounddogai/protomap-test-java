package com.acme.finance.closeops.periodclose.rule;

/** One step of the period close notice calculation. */
public interface PeriodCloseNoticeModifier {
    String describe();

    double adjust(PeriodCloseNotice item, double value);
}
