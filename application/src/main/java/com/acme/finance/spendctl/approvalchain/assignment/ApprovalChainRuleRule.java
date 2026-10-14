package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;

/** A rule a approval chain rule must pass. Check returns its problems, or none. */
public interface ApprovalChainRuleRule {
    List<String> check(ApprovalChainRule item);
}
