package com.acme.finance.closeops.periodclose.agreement;

/** One step of the period close manifest calculation. */
public interface PeriodCloseManifestStep {
    String describe();

    double adjust(PeriodCloseManifest item, double value);
}
