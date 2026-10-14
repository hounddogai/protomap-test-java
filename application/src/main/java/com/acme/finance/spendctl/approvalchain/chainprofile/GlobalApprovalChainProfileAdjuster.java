package com.acme.finance.spendctl.approvalchain.chainprofile;

/** One step of the global approval chain profile calculation. */
public interface GlobalApprovalChainProfileAdjuster {
    String describe();

    double adjust(GlobalApprovalChainProfile item, double value);
}
