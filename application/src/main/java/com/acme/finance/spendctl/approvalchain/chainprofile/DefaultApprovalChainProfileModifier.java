package com.acme.finance.spendctl.approvalchain.chainprofile;

/** One step of the default approval chain profile calculation. */
public interface DefaultApprovalChainProfileModifier {
    String describe();

    double adjust(DefaultApprovalChainProfile item, double value);
}
