package com.acme.finance.spendctl.approvalchain.summary;

import java.util.List;

/** A rule a approval chain cycle must pass. Check returns its problems, or none. */
public interface ApprovalChainCycleRule {
    List<String> check(ApprovalChainCycle item);
}
