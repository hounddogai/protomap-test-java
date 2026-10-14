package com.acme.finance.spendctl.approvalchain.review;

/** One step of the approval chain segment calculation. */
public interface ApprovalChainSegmentStep {
    String describe();

    double adjust(ApprovalChainSegment item, double value);
}
