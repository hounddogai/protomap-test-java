package com.acme.finance.regreport.filing.profile;

/** One step of the filing profile calculation. */
public interface FilingProfileStep {
    String describe();

    double adjust(FilingProfile item, double value);
}
