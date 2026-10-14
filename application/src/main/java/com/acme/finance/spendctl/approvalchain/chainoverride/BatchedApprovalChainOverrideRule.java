package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.List;

/** A rule a batched approval chain override must pass. Check returns its problems, or none. */
public interface BatchedApprovalChainOverrideRule {
    List<String> check(BatchedApprovalChainOverride item);
}
