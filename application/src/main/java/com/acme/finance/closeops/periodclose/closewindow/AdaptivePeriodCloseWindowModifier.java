package com.acme.finance.closeops.periodclose.closewindow;

/** One step of the adaptive period close window calculation. */
public interface AdaptivePeriodCloseWindowModifier {
    String describe();

    double adjust(AdaptivePeriodCloseWindow item, double value);
}
