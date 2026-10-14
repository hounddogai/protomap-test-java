package com.acme.finance.leasing.rightofuse.segment;

/** One step of the right of use variance calculation. */
public interface RightOfUseVarianceModifier {
    String describe();

    double adjust(RightOfUseVariance item, double value);
}
