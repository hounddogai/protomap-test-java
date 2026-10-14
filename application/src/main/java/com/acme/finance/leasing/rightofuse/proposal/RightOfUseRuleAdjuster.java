package com.acme.finance.leasing.rightofuse.proposal;

/** One step of the right of use rule calculation. */
public interface RightOfUseRuleAdjuster {
    String describe();

    double adjust(RightOfUseRule item, double value);
}
