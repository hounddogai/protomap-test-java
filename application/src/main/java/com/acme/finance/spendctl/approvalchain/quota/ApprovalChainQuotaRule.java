package com.acme.finance.spendctl.approvalchain.quota;

import java.util.List;

/** A rule a approval chain quota must pass. Check returns its problems, or none. */
public interface ApprovalChainQuotaRule {
    List<String> check(ApprovalChainQuota item);
}
