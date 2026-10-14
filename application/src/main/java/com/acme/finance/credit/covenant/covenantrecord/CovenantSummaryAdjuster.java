package com.acme.finance.credit.covenant.covenantrecord;

/** One step of the covenant summary calculation. */
public interface CovenantSummaryAdjuster {
    String describe();

    double adjust(CovenantSummary item, double value);
}
