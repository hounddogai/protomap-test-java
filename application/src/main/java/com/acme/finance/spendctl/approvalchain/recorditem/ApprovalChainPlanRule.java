package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;

/** A rule a approval chain plan must pass. Check returns its problems, or none. */
public interface ApprovalChainPlanRule {
    List<String> check(ApprovalChainPlan item);
}
