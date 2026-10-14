package com.acme.finance.spendctl.approvalchain.batch;

import java.util.List;

/** A rule a approval chain batch must pass. Check returns its problems, or none. */
public interface ApprovalChainBatchRule {
    List<String> check(ApprovalChainBatch item);
}
