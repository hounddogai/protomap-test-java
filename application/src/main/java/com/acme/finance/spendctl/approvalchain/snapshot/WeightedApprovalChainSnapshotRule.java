package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.List;

/** A rule a weighted approval chain snapshot must pass. Check returns its problems, or none. */
public interface WeightedApprovalChainSnapshotRule {
    List<String> check(WeightedApprovalChainSnapshot item);
}
