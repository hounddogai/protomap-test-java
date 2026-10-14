package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;

/** A rule a adaptive approval chain threshold must pass. Check returns its problems, or none. */
public interface AdaptiveApprovalChainThresholdRule {
    List<String> check(AdaptiveApprovalChainThreshold item);
}
