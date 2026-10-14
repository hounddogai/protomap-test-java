package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;

/** A rule a manual approval chain claim must pass. Check returns its problems, or none. */
public interface ManualApprovalChainClaimRule {
    List<String> check(ManualApprovalChainClaim item);
}
