package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.List;

/** A rule a approval chain request must pass. Check returns its problems, or none. */
public interface ApprovalChainRequestRule {
    List<String> check(ApprovalChainRequest item);
}
