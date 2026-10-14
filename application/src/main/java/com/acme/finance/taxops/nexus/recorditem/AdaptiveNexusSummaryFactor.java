package com.acme.finance.taxops.nexus.recorditem;

/** One step of the adaptive nexus summary calculation. */
public interface AdaptiveNexusSummaryFactor {
    String describe();

    double adjust(AdaptiveNexusSummary item, double value);
}
