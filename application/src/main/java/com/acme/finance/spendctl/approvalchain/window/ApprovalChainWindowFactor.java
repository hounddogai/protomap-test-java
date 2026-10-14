package com.acme.finance.spendctl.approvalchain.window;

/** One step of the approval chain window calculation. */
public interface ApprovalChainWindowFactor {
    String describe();

    double adjust(ApprovalChainWindow item, double value);
}
