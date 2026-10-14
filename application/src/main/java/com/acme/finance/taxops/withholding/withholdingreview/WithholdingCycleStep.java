package com.acme.finance.taxops.withholding.withholdingreview;

/** One step of the withholding cycle calculation. */
public interface WithholdingCycleStep {
    String describe();

    double adjust(WithholdingCycle item, double value);
}
