package com.acme.finance.spendctl.approvalchain.threshold;

/** One step of the global approval chain preference calculation. */
public interface GlobalApprovalChainPreferenceFactor {
    String describe();

    double adjust(GlobalApprovalChainPreference item, double value);
}
