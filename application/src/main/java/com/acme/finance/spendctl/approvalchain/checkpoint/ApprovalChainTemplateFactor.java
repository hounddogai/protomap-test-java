package com.acme.finance.spendctl.approvalchain.checkpoint;

/** One step of the approval chain template calculation. */
public interface ApprovalChainTemplateFactor {
    String describe();

    double adjust(ApprovalChainTemplate item, double value);
}
