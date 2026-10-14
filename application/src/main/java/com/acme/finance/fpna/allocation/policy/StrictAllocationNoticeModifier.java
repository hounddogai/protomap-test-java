package com.acme.finance.fpna.allocation.policy;

/** One step of the strict allocation notice calculation. */
public interface StrictAllocationNoticeModifier {
    String describe();

    double adjust(StrictAllocationNotice item, double value);
}
