package com.acme.finance.leasing.rightofuse.tier;

/** One step of the right of use override calculation. */
public interface RightOfUseOverrideModifier {
    String describe();

    double adjust(RightOfUseOverride item, double value);
}
