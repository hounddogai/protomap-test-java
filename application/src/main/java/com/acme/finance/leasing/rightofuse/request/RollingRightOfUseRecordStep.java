package com.acme.finance.leasing.rightofuse.request;

/** One step of the rolling right of use record calculation. */
public interface RollingRightOfUseRecordStep {
    String describe();

    double adjust(RollingRightOfUseRecord item, double value);
}
