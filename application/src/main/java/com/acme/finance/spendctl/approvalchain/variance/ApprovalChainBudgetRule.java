package com.acme.finance.spendctl.approvalchain.variance;

import java.util.List;

/** A rule a approval chain budget must pass. Check returns its problems, or none. */
public interface ApprovalChainBudgetRule {
    List<String> check(ApprovalChainBudget item);
}
