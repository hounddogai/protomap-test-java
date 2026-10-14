package com.acme.finance.investor.allocation.profile;

/** One step of the legacy allocation mapping calculation. */
public interface LegacyAllocationMappingFactor {
    String describe();

    double adjust(LegacyAllocationMapping item, double value);
}
