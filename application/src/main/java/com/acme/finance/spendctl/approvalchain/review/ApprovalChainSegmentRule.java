package com.acme.finance.spendctl.approvalchain.review;

import java.util.List;

/** A rule a approval chain segment must pass. Check returns its problems, or none. */
public interface ApprovalChainSegmentRule {
    List<String> check(ApprovalChainSegment item);
}
