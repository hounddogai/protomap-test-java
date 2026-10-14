package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.List;

/** A rule a approval chain adjustment must pass. Check returns its problems, or none. */
public interface ApprovalChainAdjustmentRule {
    List<String> check(ApprovalChainAdjustment item);
}
