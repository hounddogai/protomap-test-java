package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.List;

/** A rule a approval chain tier must pass. Check returns its problems, or none. */
public interface ApprovalChainTierRule {
    List<String> check(ApprovalChainTier item);
}
