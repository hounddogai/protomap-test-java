package com.acme.finance.spendctl.approvalchain.variance;

import java.util.List;

/** A rule a approval chain target must pass. Check returns its problems, or none. */
public interface ApprovalChainTargetRule {
    List<String> check(ApprovalChainTarget item);
}
