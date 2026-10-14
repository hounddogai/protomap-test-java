package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.List;

/** A rule a strict approval chain quota must pass. Check returns its problems, or none. */
public interface StrictApprovalChainQuotaRule {
    List<String> check(StrictApprovalChainQuota item);
}
