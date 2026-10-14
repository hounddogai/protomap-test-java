package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.List;

/** A rule a approval chain digest must pass. Check returns its problems, or none. */
public interface ApprovalChainDigestRule {
    List<String> check(ApprovalChainDigest item);
}
