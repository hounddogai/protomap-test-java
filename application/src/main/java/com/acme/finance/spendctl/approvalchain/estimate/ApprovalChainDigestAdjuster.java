package com.acme.finance.spendctl.approvalchain.estimate;

/** One step of the approval chain digest calculation. */
public interface ApprovalChainDigestAdjuster {
    String describe();

    double adjust(ApprovalChainDigest item, double value);
}
