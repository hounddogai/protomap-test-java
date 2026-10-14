package com.acme.finance.revrec.performanceobligation.obligationentry;

/** One step of the performance obligation draft calculation. */
public interface PerformanceObligationDraftModifier {
    String describe();

    double adjust(PerformanceObligationDraft item, double value);
}
