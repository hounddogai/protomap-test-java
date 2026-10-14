package com.acme.finance.leasing.rightofuse.proposal;

/** One step of the right of use mapping calculation. */
public interface RightOfUseMappingFactor {
    String describe();

    double adjust(RightOfUseMapping item, double value);
}
