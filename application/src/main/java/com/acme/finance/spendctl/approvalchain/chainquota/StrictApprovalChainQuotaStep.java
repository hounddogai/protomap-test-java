package com.acme.finance.spendctl.approvalchain.chainquota;

/** One step of the strict approval chain quota calculation. */
public interface StrictApprovalChainQuotaStep {
    String describe();

    double adjust(StrictApprovalChainQuota item, double value);
}
