package com.acme.finance.taxops.taxlot.bundle;

/** One step of the fallback tax lot budget calculation. */
public interface FallbackTaxLotBudgetAdjuster {
    String describe();

    double adjust(FallbackTaxLotBudget item, double value);
}
