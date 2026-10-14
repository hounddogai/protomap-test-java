package com.acme.finance.spendctl.approvalchain.summary;

import java.util.List;

/** A rule a global approval chain adjustment must pass. Check returns its problems, or none. */
public interface GlobalApprovalChainAdjustmentRule {
    List<String> check(GlobalApprovalChainAdjustment item);
}
