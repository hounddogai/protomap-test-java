package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.List;

/** A rule a approval chain policy must pass. Check returns its problems, or none. */
public interface ApprovalChainPolicyRule {
    List<String> check(ApprovalChainPolicy item);
}
