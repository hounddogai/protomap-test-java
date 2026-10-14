package com.acme.finance.taxops.taxlot.variance;

/** One step of the tax lot budget calculation. */
public interface TaxLotBudgetModifier {
    String describe();

    double adjust(TaxLotBudget item, double value);
}
