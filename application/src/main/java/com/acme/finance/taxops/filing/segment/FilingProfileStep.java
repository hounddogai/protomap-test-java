package com.acme.finance.taxops.filing.segment;

/** One step of the filing profile calculation. */
public interface FilingProfileStep {
    String describe();

    double adjust(FilingProfile item, double value);
}
