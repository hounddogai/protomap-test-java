package com.acme.finance.closeops.periodclose.window;

/** One step of the period close exception calculation. */
public interface PeriodCloseExceptionStep {
    String describe();

    double adjust(PeriodCloseException item, double value);
}
