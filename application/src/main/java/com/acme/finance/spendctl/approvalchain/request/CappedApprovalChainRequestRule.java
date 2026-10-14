package com.acme.finance.spendctl.approvalchain.request;

import java.util.List;

/** A rule a capped approval chain request must pass. Check returns its problems, or none. */
public interface CappedApprovalChainRequestRule {
    List<String> check(CappedApprovalChainRequest item);
}
