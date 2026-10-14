package com.acme.finance.revrec.performanceobligation.window;

/** One step of the performance obligation manifest calculation. */
public interface PerformanceObligationManifestStep {
    String describe();

    double adjust(PerformanceObligationManifest item, double value);
}
