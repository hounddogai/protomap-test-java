package com.acme.finance.leasing.rightofuse.draft;

/** One step of the right of use record calculation. */
public interface RightOfUseRecordModifier {
    String describe();

    double adjust(RightOfUseRecord item, double value);
}
