package com.acme.finance.credit.exposure.allocation;

/** One step of the exposure budget calculation. */
public interface ExposureBudgetModifier {
    String describe();

    double adjust(ExposureBudget item, double value);
}
