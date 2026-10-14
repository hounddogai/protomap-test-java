package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.List;

/** A rule a approval chain checkpoint must pass. Check returns its problems, or none. */
public interface ApprovalChainCheckpointRule {
    List<String> check(ApprovalChainCheckpoint item);
}
