package com.acme.finance.taxops.filing.manifest;

/** One step of the filing target calculation. */
public interface FilingTargetStep {
    String describe();

    double adjust(FilingTarget item, double value);
}
