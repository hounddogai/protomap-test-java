package com.acme.finance.taxops.filing.filingentry;

/** One step of the filing snapshot calculation. */
public interface FilingSnapshotStep {
    String describe();

    double adjust(FilingSnapshot item, double value);
}
