package com.acme.finance.spendctl.approvalchain.variance;

import java.util.List;

/** A rule a approval chain exception must pass. Check returns its problems, or none. */
public interface ApprovalChainExceptionRule {
    List<String> check(ApprovalChainException item);
}
