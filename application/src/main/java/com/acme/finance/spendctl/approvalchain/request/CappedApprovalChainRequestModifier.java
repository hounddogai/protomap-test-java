package com.acme.finance.spendctl.approvalchain.request;

/** One step of the capped approval chain request calculation. */
public interface CappedApprovalChainRequestModifier {
    String describe();

    double adjust(CappedApprovalChainRequest item, double value);
}
