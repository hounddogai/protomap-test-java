package com.acme.finance.fpna.variance.baseline;

/** One step of the manual variance budget calculation. */
public interface ManualVarianceBudgetFactor {
    String describe();

    double adjust(ManualVarianceBudget item, double value);
}
