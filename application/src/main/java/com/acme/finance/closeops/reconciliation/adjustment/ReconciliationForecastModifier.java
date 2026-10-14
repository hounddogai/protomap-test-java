package com.acme.finance.closeops.reconciliation.adjustment;

/** One step of the reconciliation forecast calculation. */
public interface ReconciliationForecastModifier {
    String describe();

    double adjust(ReconciliationForecast item, double value);
}
