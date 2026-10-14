package com.acme.finance.leasing.rightofuse.userollup;

/** One step of the right of use policy calculation. */
public interface RightOfUsePolicyAdjuster {
    String describe();

    double adjust(RightOfUsePolicy item, double value);
}
