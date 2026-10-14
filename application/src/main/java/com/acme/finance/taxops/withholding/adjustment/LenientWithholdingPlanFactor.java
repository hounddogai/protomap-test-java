package com.acme.finance.taxops.withholding.adjustment;

/** One step of the lenient withholding plan calculation. */
public interface LenientWithholdingPlanFactor {
    String describe();

    double adjust(LenientWithholdingPlan item, double value);
}
