package com.acme.finance.regreport.filing.checkpoint;

/** One step of the filing snapshot calculation. */
public interface FilingSnapshotStep {
    String describe();

    double adjust(FilingSnapshot item, double value);
}
