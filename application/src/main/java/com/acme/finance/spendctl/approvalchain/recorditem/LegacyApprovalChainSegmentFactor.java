package com.acme.finance.spendctl.approvalchain.recorditem;

/** One step of the legacy approval chain segment calculation. */
public interface LegacyApprovalChainSegmentFactor {
    String describe();

    double adjust(LegacyApprovalChainSegment item, double value);
}
