package com.acme.finance.spendctl.approvalchain.profile;

import java.util.List;

/** A rule a approval chain threshold must pass. Check returns its problems, or none. */
public interface ApprovalChainThresholdRule {
    List<String> check(ApprovalChainThreshold item);
}
