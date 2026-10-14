package com.acme.finance.spendctl.approvalchain.summary;

import java.util.List;

/** A rule a capped approval chain checkpoint must pass. Check returns its problems, or none. */
public interface CappedApprovalChainCheckpointRule {
    List<String> check(CappedApprovalChainCheckpoint item);
}
