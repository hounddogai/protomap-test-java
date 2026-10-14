package com.acme.finance.leasing.rightofuse.request;

/** One step of the pending right of use request calculation. */
public interface PendingRightOfUseRequestFactor {
    String describe();

    double adjust(PendingRightOfUseRequest item, double value);
}
