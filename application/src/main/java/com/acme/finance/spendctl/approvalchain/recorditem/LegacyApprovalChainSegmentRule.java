package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;

/** A rule a legacy approval chain segment must pass. Check returns its problems, or none. */
public interface LegacyApprovalChainSegmentRule {
    List<String> check(LegacyApprovalChainSegment item);
}
