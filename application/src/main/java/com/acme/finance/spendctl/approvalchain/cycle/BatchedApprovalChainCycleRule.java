package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.List;

/** A rule a batched approval chain cycle must pass. Check returns its problems, or none. */
public interface BatchedApprovalChainCycleRule {
    List<String> check(BatchedApprovalChainCycle item);
}
